package gov.epa.exp_data_gathering.parse;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import gov.epa.api.ExperimentalConstants;

/**
 * @author TMARTI02
 */
public class TestGuidelineFormatter {

    // -------------------------------------------------------------------------
    // Public API
    // -------------------------------------------------------------------------
    public static String normalizeTestGuidelineUsingMap(String guideline) {
        if (guideline == null) return null;

        String raw = guideline.trim();
        if (raw.isEmpty()) return raw;

        String s = preClean(raw);
        s = fixSpelling(s);

        String normalizedRaw = normalizeKey(raw);
        String normalizedCleaned = normalizeKey(s);

        // 1) Exact / near-exact lookup first
        String exact = lookupExactGuideline(normalizedCleaned, normalizedRaw);
        if (exact != null) {
            return attachYearIfAppropriate(exact, raw, s);
        }

        // 2) Low-information / placeholders
        String placeholder = placeholderLabel(normalizedCleaned);
        if (placeholder != null) return placeholder;

        // 3) OECD family
        String oecd = normalizeOecdGuideline(s, raw);
        if (oecd != null) return oecd;

        // 4) EPA family
        String epa = normalizeEpaGuideline(s, raw);
        if (epa != null) return epa;

        // 5) ASTM family
        String astm = normalizeAstmGuideline(s, raw);
        if (astm != null) return astm;

        // 6) Japan / MITI / CSCL family
        String japan = normalizeJapanGuideline(s, raw);
        if (japan != null) return japan;

        // 7) Publication-like references should stay intact
        if (looksLikePublication(s)) {
//            return tidyCapitalization(s);
            return s;
        }
        
//    	if(!s.equals(tidyCapitalization(s))) {
//    		System.out.println(s+"\t"+tidyCapitalization(s));
//    	}
    
        // 8) Final fallback
        return tidyCapitalization(s);
    }

    // -------------------------------------------------------------------------
    // Lookup using ExperimentalConstants
    // -------------------------------------------------------------------------
    private static String lookupExactGuideline(String cleanedKey, String rawKey) {
        String exact = ExperimentalConstants.guidelineHashMap.get(cleanedKey);
        if (exact != null) return exact;

        exact = ExperimentalConstants.guidelineHashMap.get(rawKey);
        if (exact != null) return exact;

        for (Map.Entry<String, String> e : ExperimentalConstants.guidelineHashMap.entrySet()) {
            String k = normalizeKey(e.getKey());
            if (k.equals(cleanedKey) || k.equals(rawKey)) return e.getValue();
        }
        return null;
    }

    // -------------------------------------------------------------------------
    // OECD normalization
    // -------------------------------------------------------------------------
    private static String normalizeOecdGuideline(String s, String raw) {
        String n = normalizeKey(s);

        // High-priority 305 family
        String family = normalizeOecd305Family(s, raw);
        if (family != null) return family;

        // OECD 203 / 210 / 319A / 319B and generic numbered OECD entries
        Matcher m = ExperimentalConstants.PATTERN_OECD_GENERIC.matcher(n);
        if (m.find()) {
            String code = m.group(1) != null ? m.group(1).toUpperCase(Locale.ROOT) : null;
            if (code == null || code.isEmpty()) return withYear(ExperimentalConstants.GUIDELINE_OECD, raw, s);

            // Preserve alphanumeric suffixes like 319A, 319B
            if (ExperimentalConstants.OECD_203_CODES.contains(code)) {
                return appendYearIfPresent(ExperimentalConstants.GUIDELINE_OECD_203, extractBestYear(raw, s));
            }
            if (ExperimentalConstants.OECD_210_CODES.contains(code)) {
                return appendYearIfPresent(ExperimentalConstants.GUIDELINE_OECD_210, extractBestYear(raw, s));
            }
            if (ExperimentalConstants.OECD_319A_CODES.contains(code)) {
                return appendYearIfPresent(ExperimentalConstants.GUIDELINE_OECD_319A, extractBestYear(raw, s));
            }
            if (ExperimentalConstants.OECD_319B_CODES.contains(code)) {
                return appendYearIfPresent(ExperimentalConstants.GUIDELINE_OECD_319B, extractBestYear(raw, s));
            }

            if (ExperimentalConstants.OECD_305_CODES.contains(code)) {
                return appendYearIfPresent(ExperimentalConstants.GUIDELINE_OECD_305, extractBestYear(raw, s));
            }

            // Generic OECD guideline 305C / 305-II / etc.
            if (code.startsWith("305")) {
                String suffix = code.length() > 3 ? code.substring(3) : "";
                String canon = canonicalOecd305Suffix(suffix);
                String base = baseForOecd305Suffix(canon);
                return appendYearIfPresent(base, extractBestYear(raw, s));
            }

            return ExperimentalConstants.GUIDELINE_OECD_PREFIX + code;
        }

        // If "OECD" appears without a recognized number
        if (n.contains("OECD")) {
            Integer year = extractBestYear(raw, s);
            return year != null ? ExperimentalConstants.GUIDELINE_OECD + " (" + year + ")" : ExperimentalConstants.GUIDELINE_OECD;
        }

        return null;
    }

    private static String normalizeOecd305Family(String s, String raw) {
        String n = normalizeKey(s);
        Matcher m = ExperimentalConstants.PATTERN_OECD_305_FAMILY.matcher(n);
        if (!m.find()) return null;

        String suffix = m.group(1);
        Integer year = extractBestYear(raw, s);

        String canonicalSuffix = canonicalOecd305Suffix(suffix);
        String base = baseForOecd305Suffix(canonicalSuffix);

        return appendYearIfPresent(base, year);
    }

    private static String baseForOecd305Suffix(String canonicalSuffix) {
        if (canonicalSuffix == null) return ExperimentalConstants.GUIDELINE_OECD_305;

        switch (canonicalSuffix) {
            case ExperimentalConstants.OECD_305_SUFFIX_I:
                return ExperimentalConstants.GUIDELINE_OECD_305I;
            case ExperimentalConstants.OECD_305_SUFFIX_II:
                return ExperimentalConstants.GUIDELINE_OECD_305II;
            case ExperimentalConstants.OECD_305_SUFFIX_III:
                return ExperimentalConstants.GUIDELINE_OECD_305III;
            case ExperimentalConstants.OECD_305_SUFFIX_A:
                return ExperimentalConstants.GUIDELINE_OECD_305A;
            case ExperimentalConstants.OECD_305_SUFFIX_B:
                return ExperimentalConstants.GUIDELINE_OECD_305B;
            case ExperimentalConstants.OECD_305_SUFFIX_C:
                return ExperimentalConstants.GUIDELINE_OECD_305C;
            case ExperimentalConstants.OECD_305_SUFFIX_D:
                return ExperimentalConstants.GUIDELINE_OECD_305D;
            case ExperimentalConstants.OECD_305_SUFFIX_E:
                return ExperimentalConstants.GUIDELINE_OECD_305E;
            default:
                return ExperimentalConstants.GUIDELINE_OECD_305;
        }
    }

    private static String canonicalOecd305Suffix(String suffix) {
        if (suffix == null) return null;
        String x = normalizeKey(suffix).replace(" ", "");

        if (ExperimentalConstants.OECD_305_SUFFIX_I_ALIASES.contains(x)) return ExperimentalConstants.OECD_305_SUFFIX_I;
        if (ExperimentalConstants.OECD_305_SUFFIX_II_ALIASES.contains(x)) return ExperimentalConstants.OECD_305_SUFFIX_II;
        if (ExperimentalConstants.OECD_305_SUFFIX_III_ALIASES.contains(x)) return ExperimentalConstants.OECD_305_SUFFIX_III;
        if (ExperimentalConstants.OECD_305_SUFFIX_A_ALIASES.contains(x)) return ExperimentalConstants.OECD_305_SUFFIX_A;
        if (ExperimentalConstants.OECD_305_SUFFIX_B_ALIASES.contains(x)) return ExperimentalConstants.OECD_305_SUFFIX_B;
        if (ExperimentalConstants.OECD_305_SUFFIX_C_ALIASES.contains(x)) return ExperimentalConstants.OECD_305_SUFFIX_C;
        if (ExperimentalConstants.OECD_305_SUFFIX_D_ALIASES.contains(x)) return ExperimentalConstants.OECD_305_SUFFIX_D;
        if (ExperimentalConstants.OECD_305_SUFFIX_E_ALIASES.contains(x)) return ExperimentalConstants.OECD_305_SUFFIX_E;

        return null;
    }

    private static String withYear(String canonical, String raw, String cleaned) {
        return appendYearIfPresent(canonical, extractBestYear(raw, cleaned));
    }

    private static String attachYearIfAppropriate(String canonical, String raw, String cleaned) {
        if (canonical == null) return null;
        if (canonical.matches(".*\\(\\d{4}\\)$")) return canonical;
        return appendYearIfPresent(canonical, extractBestYear(raw, cleaned));
    }

    private static String appendYearIfPresent(String canonical, Integer year) {
        if (canonical == null) return null;
        if (year == null) return canonical;
        if (ExperimentalConstants.OTHER.equals(canonical)) return canonical;
        if (canonical.matches(".*\\(\\d{4}\\)$")) return canonical;
        return canonical + " (" + year + ")";
    }

    // -------------------------------------------------------------------------
    // EPA normalization
    // -------------------------------------------------------------------------
    private static String normalizeEpaGuideline(String s, String raw) {
        String n = normalizeKey(s);

        Matcher m = ExperimentalConstants.PATTERN_EPA_OPPTS.matcher(n);
        if (m.find()) {
            String code = m.group(1);
            String title = m.group(2) != null ? " (" + cleanTitle(m.group(2)) + ")" : "";
            return ExperimentalConstants.EPA_OPPTS_PREFIX + code + title;
        }

        m = ExperimentalConstants.PATTERN_EPA_OPP.matcher(n);
        if (m.find()) {
            String code = m.group(1);
            String title = m.group(2) != null ? " (" + cleanTitle(m.group(2)) + ")" : "";
            return ExperimentalConstants.EPA_OPP_PREFIX + code + title;
        }

        m = ExperimentalConstants.PATTERN_EPA_OTS.matcher(n);
        if (m.find()) {
            String code = m.group(1);
            String title = m.group(2) != null ? " (" + cleanTitle(m.group(2)) + ")" : "";
            return ExperimentalConstants.EPA_OTS_PREFIX + code + title;
        }

        if (n.contains("US EPA") || n.contains("USEPA") || n.contains("EPA OPPTS") || n.contains("EPA OPP") || n.contains("EPA OTS")) {
            return ExperimentalConstants.guidelineHashMap.getOrDefault(raw, ExperimentalConstants.GUIDELINE_US_EPA);
        }

        return null;
    }

    // -------------------------------------------------------------------------
    // ASTM normalization
    // -------------------------------------------------------------------------
    private static String normalizeAstmGuideline(String s, String raw) {
        String n = normalizeKey(s);

        Matcher m = ExperimentalConstants.PATTERN_ASTM_E.matcher(n);
        if (m.find()) {
            String code = m.group(1).toUpperCase(Locale.ROOT).replaceAll("^-*", "");
            if (!code.startsWith("E")) code = "E" + code;
            return ExperimentalConstants.ASTM_PREFIX + code;
        }

        m = ExperimentalConstants.PATTERN_ASTM_DRAFT_NO.matcher(n);
        if (m.find()) return ExperimentalConstants.ASTM_DRAFT_PREFIX + m.group(1);

        if (n.contains("ASTM")) return ExperimentalConstants.ASTM_PREFIX_TRUNCATED;

        return null;
    }

    // -------------------------------------------------------------------------
    // Japan / MITI / CSCL normalization
    // -------------------------------------------------------------------------
    private static String normalizeJapanGuideline(String s, String raw) {
        String n = normalizeKey(s);

        if (n.contains(ExperimentalConstants.JAPAN_YAKUSHOKUHATSU_0331_NO7_KEY1)
                || n.contains(ExperimentalConstants.JAPAN_YAKUSHOKUHATSU_0331_NO7_KEY2)) {
            return ExperimentalConstants.GUIDELINE_JAPAN_CSCL_YAKUSHOKUHATSU_0331_NO7;
        }

        if (n.contains(ExperimentalConstants.JAPAN_LAW117_KEY1)
                || n.contains(ExperimentalConstants.JAPAN_LAW117_KEY2)
                || n.contains(ExperimentalConstants.JAPAN_LAW117_KEY3)) {
            return ExperimentalConstants.GUIDELINE_JAPAN_LAW_117;
        }

        if (n.contains(ExperimentalConstants.JAPAN_KANPOGYO_KEY)
                || n.contains(ExperimentalConstants.JAPAN_YAKUHATSU_KEY)
                || n.contains(ExperimentalConstants.JAPAN_KIKYOKU_KEY)
                || n.contains(ExperimentalConstants.MITI_KEY)
                || n.contains(ExperimentalConstants.JAPAN_METI_KEY)) {

            if (n.contains(ExperimentalConstants.JAPAN_BIOCONCENTRATION_KEY)
                    || n.contains(ExperimentalConstants.JAPAN_ACCUMULATION_KEY)
                    || n.contains(ExperimentalConstants.JAPAN_BIOACCUMULATION_KEY)) {
                if (n.contains(ExperimentalConstants.JAPAN_KANPOGYO_KEY)
                        && n.contains(ExperimentalConstants.JAPAN_YAKUHATSU_KEY)
                        && n.contains(ExperimentalConstants.JAPAN_KIKYOKU_KEY)) {
                    return ExperimentalConstants.GUIDELINE_JAPAN_CSCL_FULL;
                }
                return ExperimentalConstants.GUIDELINE_JAPAN_UNSPECIFIED;
            }

            if (n.contains(ExperimentalConstants.JAPAN_KANPOGYO_KEY)
                    && n.contains(ExperimentalConstants.JAPAN_YAKUHATSU_KEY)
                    && n.contains(ExperimentalConstants.JAPAN_KIKYOKU_KEY)) {
                return ExperimentalConstants.GUIDELINE_JAPAN_CSCL_FULL;
            }

            return n.contains(ExperimentalConstants.JAPAN_METI_KEY) ? ExperimentalConstants.MITI : ExperimentalConstants.MITI;
        }

        return null;
    }

    // -------------------------------------------------------------------------
    // Placeholders
    // -------------------------------------------------------------------------
    private static String placeholderLabel(String s) {
        String n = normalizeKey(s);

        if (ExperimentalConstants.PLACEHOLDER_LOW_INFO.contains(n)) return ExperimentalConstants.OTHER;

        for (String token : ExperimentalConstants.PLACEHOLDER_CONTAINS) {
            if (n.contains(token)) return ExperimentalConstants.OTHER;
        }
        return null;
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------
    private static String normalizeKey(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFKC)
                .trim()
                .toUpperCase(Locale.ROOT)
                .replace('’', '\'')
                .replace('“', '"')
                .replace('”', '"')
                .replace('–', '-')
                .replace('—', '-')
                .replaceAll("\\s+", " ")
                .replaceAll("\\s*([,;:()\\[\\]])\\s*", "$1")
                .replaceAll("\\s*-\\s*", "-")
                .replaceAll("\\.+$", "");
    }

    private static Integer extractBestYear(String raw, String cleaned) {
        Integer y = extractYear(raw);
        if (y != null) return y;
        return extractYear(cleaned);
    }

    private static Integer extractYear(String s) {
        if (s == null) return null;
        Matcher m = ExperimentalConstants.PATTERN_YEAR.matcher(s);
        if (m.find()) {
            try {
                int year = Integer.parseInt(m.group());
                if (year >= 1800 && year <= 2100) return year;
            } catch (Exception ignored) {}
        }
        return null;
    }

    private static String preClean(String s) {
        s = Normalizer.normalize(s, Normalizer.Form.NFKC);
        s = s.replace("\u2013", "-").replace("\u2014", "-");
        s = s.replaceAll("[<>«»]", "");
        s = s.replaceAll("[“”\"‟\u2018\u2019]+", "");
        s = s.replaceAll("\\?+", "");
        s = s.replaceAll("\\s+", " ").trim();
        s = s.replaceAll("\\s+([\\-:,;])", "$1");
        s = s.replaceAll("([\\-:,;])\\s+", "$1 ");
        s = s.replaceAll("\\.+$", "");
        return s;
    }

    private static String fixSpelling(String s) {
        for (Map.Entry<Pattern, String> e : ExperimentalConstants.SPELLING_FIXES.entrySet()) {
            s = e.getKey().matcher(s).replaceAll(e.getValue());
        }
        return s;
    }

    private static boolean looksLikePublication(String s) {
        boolean hasYear = ExperimentalConstants.PATTERN_YEAR.matcher(s).find();
        boolean hasAuthors = ExperimentalConstants.PATTERN_AUTHOR.matcher(s).find()
                || s.contains("ET AL")
                || s.contains("et al");
        boolean hasJournalish = ExperimentalConstants.PATTERN_JOURNALISH.matcher(s).find();
        return hasYear && (hasAuthors || hasJournalish);
    }

    private static String tidyCapitalization(String s) {
        if (s == null || s.isEmpty()) return s;
        if (looksLikePublication(s) && Character.isLowerCase(s.charAt(0))) {
            return Character.toUpperCase(s.charAt(0)) + s.substring(1);
        }
        if (s.length() > 10 && s.equals(s.toUpperCase(Locale.ROOT))) {
            String lower = s.toLowerCase(Locale.ROOT);
            return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
        } else if (s.length() > 6 && s.equals(s.toLowerCase(Locale.ROOT))) {
            return Character.toUpperCase(s.charAt(0)) + s.substring(1);
        } else if (Character.isLowerCase(s.charAt(0))) {
            return Character.toUpperCase(s.charAt(0)) + s.substring(1);
        }
        return s;
    }

    private static String cleanTitle(String t) {
        String s = t.replaceAll("\\s+", " ").trim();
        if (s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase(Locale.ROOT) + s.substring(1).toLowerCase(Locale.ROOT);
    }
}