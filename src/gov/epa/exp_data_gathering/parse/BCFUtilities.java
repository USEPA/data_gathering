package gov.epa.exp_data_gathering.parse;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import gov.epa.api.ExperimentalConstants;
import gov.epa.exp_data_gathering.parse.Arnot2006.ParseArnot2006;
import gov.epa.exp_data_gathering.parse.Burkhard.ParseBurkhard;
import gov.epa.exp_data_gathering.parse.ECOTOX.ParseEcotox;
import gov.epa.exp_data_gathering.parse.ITRC.ParseITRC;
import gov.epa.exp_data_gathering.parse.QSAR_ToolBox2.ParseQSAR_ToolBox2;

/**
 * @author TMARTI02
 */
public class BCFUtilities {

	public static boolean addLipidFraction = false;


	/**
	 * Creates files for all BCF sources all at once:
	 */
	public void ParseBCFSources() {

		List<String> propertyNames = Arrays.asList(ExperimentalConstants.strBCF, ExperimentalConstants.strBAF);
		boolean generateOriginalRecords = false;

		for (String propertyName : propertyNames) {
			System.out.println("\n**********************\n" + propertyName);
			createArnotFiles(generateOriginalRecords, propertyName);
			createBurkhardFiles(generateOriginalRecords, propertyName);
			createEcotoxFiles(generateOriginalRecords, propertyName);
			createITRC_Files(propertyName);
			createQSAR_ToolBox2Files(generateOriginalRecords);
		}
	}

	private void createQSAR_ToolBox2Files(boolean generateOriginalRecords) {
		// String [] filenames= {ParseQSAR_ToolBox2.fileNameBCF_ECHA_REACH,
		// ParseQSAR_ToolBox2.fileNameBCF_Canada,
		// ParseQSAR_ToolBox2.fileNameBCF_CEFIC, ParseQSAR_ToolBox2.fileNameBCF_NITE};

		// String[] filenames = { ParseQSAR_ToolBox2.fileNameBCF_ECHA_REACHNew,
		// 		ParseQSAR_ToolBox2.fileNameBCF_ECHA_REACHNew2, ParseQSAR_ToolBox2.fileNameBCF_CanadaNew,
		// 		ParseQSAR_ToolBox2.fileNameBCF_CEFICNew, ParseQSAR_ToolBox2.fileNameBCF_NITENew };

		String[] filenames = { ParseQSAR_ToolBox2.fileNameBCF_ECHA_REACHNew,
				ParseQSAR_ToolBox2.fileNameBCF_CanadaNew,
				ParseQSAR_ToolBox2.fileNameBCF_CEFICNew, ParseQSAR_ToolBox2.fileNameBCF_NITENew };
		
		for (String filename : filenames) {
			ParseQSAR_ToolBox2 p = new ParseQSAR_ToolBox2(filename);
			p.generateOriginalJSONRecords = generateOriginalRecords;// *** set to true on first run
			p.removeDuplicates = false;
			p.writeJsonExperimentalRecordsFile = true;
			p.writeExcelExperimentalRecordsFile = true;
			p.writeExcelFileByProperty = true;
			p.writeCheckingExcelFile = false;// creates random sample spreadsheet
			p.createFiles();
			System.out.println("********************************************\n");
		}
	}

	private void createITRC_Files(String propertyName) {
		ParseITRC p = new ParseITRC(propertyName);
		p.generateOriginalJSONRecords = true;
		p.removeDuplicates = false;// dont know which one is right
		p.writeCheckingExcelFile = false;
		p.createFiles();
	}

	private void createArnotFiles(boolean generateOriginalRecords, String propertyName) {
		Parse p = new ParseArnot2006(propertyName);
		p.generateOriginalJSONRecords = generateOriginalRecords;
		p.writeCheckingExcelFile = false;
		p.removeDuplicates = false;
		p.createFiles();
	}

	private void createBurkhardFiles(boolean generateOriginalRecords, String propertyName) {
		ParseBurkhard p = new ParseBurkhard(propertyName);
		p.generateOriginalJSONRecords = generateOriginalRecords;
		p.removeDuplicates = false;
		p.writeJsonExperimentalRecordsFile = true;
		p.writeExcelExperimentalRecordsFile = true;
		p.writeExcelFileByProperty = true;
		p.writeCheckingExcelFile = false;// creates random sample spreadsheet
		p.createFiles();
	}

	private void createEcotoxFiles(boolean generateOriginalRecords, String propertyName) {
		ParseEcotox p = new ParseEcotox();
		p.generateOriginalJSONRecords = generateOriginalRecords;
		p.removeDuplicates = false;// cant delete duplicates because experimental params might be different but
		// still have same number value
		p.writeJsonExperimentalRecordsFile = true;
		p.writeExcelExperimentalRecordsFile = true;
		p.writeExcelFileByProperty = true;
		p.writeCheckingExcelFile = false;// creates random sample spreadsheet
		p.init(propertyName);// in parent Parse class
		p.propertyName = propertyName;
		p.createFiles();
	}


	public static void setOpps8501730Parameters(ExperimentalRecord er) {
		// OPPTS 850.1730: reasonable defaults only when not already specified

		// Exposure type: flow-through is commonly used for bioconcentration tests,
		// but this should only be assumed if absent.
		if (er.experimental_parameters.get(ExperimentalConstants.expParamExposureType) == null) {
			er.experimental_parameters.put(ExperimentalConstants.expParamExposureType, "Flow-through");
			er.updateNote("Exposure type set to Flow-through based on OPPTS 850.1730 guideline standards");
		}

		// Wet/dry basis: wet-weight is generally the safer default if unspecified.
		if (er.experimental_parameters.get(ExperimentalConstants.expParamWetDry) == null) {
			er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Wet");
			er.updateNote("Wet-weight assumed based on OPPTS 850.1730 guideline standards");
		}

		// Measurement method: do NOT assume kinetic by default for OPPTS 850.1730.
		// It may be kinetic or steady-state depending on the study.
		// Leave unset unless explicitly provided by the record.

		// Lipid content: do NOT assume 5% lipid content.
		// The guideline may normalize results, but this is not the same as the organism's actual lipid content.
		// Leave unset unless explicitly provided by the record.
	}


	public static void setOecd305Parameters(ExperimentalRecord er) {
		// Reasonable assumptions if guideline OECD 305 was followed
		// Guideline is intended to use flow-through exposure (semi-static is
		// permissible)
		if (er.experimental_parameters.get(ExperimentalConstants.expParamExposureType) == null) {
			er.experimental_parameters.put(ExperimentalConstants.expParamExposureType, "Flow-through");
			er.updateNote("Exposure type set to Flow-through based on OECD 305 guideline standards");
		}

		// TMM: Guideline is supposed to normalize BCF to 5% lipid content but we
		// shouldnt set the lipid content to 5% arbitrarily
		// Basis_for_the_BCF will tell you if it's been normalized

		if (addLipidFraction) {
			if (er.parameter_values == null) {
				er.parameter_values = new ArrayList<>();
				ParameterValue pv = new ParameterValue();
				pv.parameter.name = ExperimentalConstants.expParamLipidPercent;
				pv.unit.abbreviation = ExperimentalConstants.str_dimensionless;
				pv.value_point_estimate = 5.0;
				er.parameter_values.add(pv);
				er.updateNote("Lipid content set to 5% based on OECD 305 guideline standards");
			} else {
				Boolean hasLipidPercent = false;
				for (ParameterValue pv : er.parameter_values) {
					if (pv.parameter.name.equals(ExperimentalConstants.expParamLipidPercent)) {
						hasLipidPercent = true;
					}
				}
				if (!hasLipidPercent) {
					ParameterValue pv = new ParameterValue();
					pv.parameter.name = ExperimentalConstants.expParamLipidPercent;
					pv.unit.abbreviation = ExperimentalConstants.str_dimensionless;
					pv.value_point_estimate = 5.0;
					er.parameter_values.add(pv);
					er.updateNote("Lipid content set to 5% based on OECD 305 guideline standards");
				}
			}
		}

		// Guideline is supposed to normalize to wet-weight, might be set elsewhere
		if (er.experimental_parameters.get(ExperimentalConstants.expParamWetDry) == null) {
			er.experimental_parameters.put(ExperimentalConstants.expParamWetDry, "Wet");
			er.updateNote("Wet-weight assumed based on OECD 305 guideline standards");
		}
		// Guideline is recommended to use kinetic BCF values but allows calculating a steady-state bioconcentration factor (\(BCF_{SS}\)), provided that steady state is actually reached during the uptake phase.
		//		if (er.experimental_parameters.get(ExperimentalConstants.expParamMeasurementMethod) == null) {
		//			er.experimental_parameters.put(ExperimentalConstants.expParamMeasurementMethod, "Kinetic");
		//			er.updateNote("Kinetic measurement method assumed based on OECD 305 guideline standards");
		//		}
	}

	public static Double parseTemperature(String tempStr, String unitStr) {
		if (tempStr == null || tempStr.trim().isEmpty())
			return null;
		try {
			double temp = Double.parseDouble(tempStr);
			if (unitStr != null) {
				unitStr = unitStr.trim().toUpperCase(Locale.ROOT);
				if (unitStr.equals("K")) {
					temp -= 273.15; // Convert Kelvin to Celsius
				} else if (unitStr.equals("F")) {
					temp = (temp - 32) * 5 / 9; // Convert Fahrenheit to Celsius
				}
			}
			return temp;
		} catch (NumberFormatException e) {
			return null; // Invalid number format
		}
	}

	
	public class TestGuidelineFormatter {

	 // -----------------------------------------------------------------------------
	 // OECD normalization
	 // Handles:
	 //   - OECD 305
	 //   - OECD 305 (1996)
	 //   - OECD Guideline 305, 2012
	 //   - OECD TEST GUIDELINE NO. 305, 2012
	 //   - OECD Guideline 305C / 305-B / 305 I, etc.
	 // -----------------------------------------------------------------------------
	 

	 // -----------------------------------------------------------------------------
	 // OECD patterns
	 // -----------------------------------------------------------------------------

	

	 
	 // -----------------------------------------------------------------------------
	 // Placeholders / low-information values
	 // -----------------------------------------------------------------------------
	 private static String placeholderLabel(String s) {
	     String n = normalizeKey(s);

	     if ("OTHER".equals(n) || "NO DATA".equals(n) || "NOT REPORTED".equals(n) || "NOT PROVIDED".equals(n)) {
	         return "Other";
	     }

	     if (n.contains("GUIDELINE NOT REPORTED") || n.contains("NOT SPECIFIED") || "OECD (UNSPECIFIED)".equals(n)) {
	         return "Other";
	     }

	     return null;
	 }

	 // -----------------------------------------------------------------------------
	 // Helpers
	 // -----------------------------------------------------------------------------
	 private static String normalizeKey(String s) {
	     return Normalizer.normalize(s, Normalizer.Form.NFKC)
	             .trim()
	             .toUpperCase(Locale.ROOT)
	             .replace("’", "'")
	             .replace("“", "\"")
	             .replace("”", "\"")
	             .replace("–", "-")
	             .replace("—", "-")
	             .replaceAll("\\s+", " ")
	             .replaceAll("\\s*([,;:()\\[\\]])\\s*", "$1")
	             .replaceAll("\\s*-\\s*", "-")
	             .replaceAll("\\.+$", "");
	 }

	 

	 private static String cleanGuidelineOECD(String guideline) {
	     if (guideline == null) return null;

	     String direct = ExperimentalConstants.guidelineHashMap.get(guideline);
	     if (direct != null) return direct;

	     String normalizedKey = normalizeKey(guideline);
	     for (Map.Entry<String, String> e : ExperimentalConstants.guidelineHashMap.entrySet()) {
	         if (normalizeKey(e.getKey()).equals(normalizedKey)) {
	             return e.getValue();
	         }
	     }

	     if (guideline.toLowerCase(Locale.ROOT).contains("oecd tg 305c")) {
	         return ExperimentalConstants.GUIDELINE_OECD_305;
	     }

	     return guideline;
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
	     Map<String, String> fixes = new LinkedHashMap<>();
	     fixes.put("\\bKanapokihatsu\\b", "Kanpokihatsu");
	     fixes.put("\\bKanhogyo\\b", "Kanpogyo");
	     fixes.put("\\bKanpogyou\\b", "Kanpogyo");
	     fixes.put("\\bYokuhatsu\\b", "Yakuhatsu");
	     fixes.put("\\bKiyoku\\b", "Kikyoku");
	     fixes.put("\\bKiyo?ku\\b", "Kikyoku");
	     fixes.put("\\bs\\s*tipulated\\b", "stipulated");
	     fixes.put("\\bwohle\\b", "whole");
	     fixes.put("\\bMollluscs\\b", "Molluscs");
	     fixes.put("\\bREPDOCUTION\\b", "REPRODUCTION");
	     fixes.put("Pestiefdes", "Pesticides");

	     for (Map.Entry<String, String> e : fixes.entrySet()) {
	         s = s.replaceAll(e.getKey(), e.getValue());
	     }
	     return s;
	 }

	 private static boolean looksLikePublication(String s) {
	     boolean hasYear = Pattern.compile("\\b(19|20)\\d{2}\\b").matcher(s).find();
	     boolean hasAuthors = Pattern.compile("(?i)[A-Z][a-z]+\\s*,\\s*[A-Z]\\.?" ).matcher(s).find()
	             || s.contains("ET AL") || s.contains("et al");
	     boolean hasJournalish = Pattern.compile("(?i)(Environ|Toxicol|Technol|Journal|Chem|Report)").matcher(s).find();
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
	     return s.substring(0, 1).toUpperCase(Locale.ROOT) + s.substring(1);
	 }

	
		// --- Public API ---
		public static String normalizeTestGuideline(String raw) {
			if (raw == null || raw.trim().isEmpty())
				return "";

			if (ExperimentalConstants.guidelineHashMapLegacy.containsKey(raw)) {
				return ExperimentalConstants.guidelineHashMapLegacy.get(raw);
			}

			String s = cleanGuidelineOECD(raw);
			s = preClean(s);
			s = fixSpelling(s);

			// Placeholders / low-information
			String ph = placeholderLabel(s);
			if (ph != null)
				return ph;

			// Preserve exact OECD Guideline forms the way you want them
			String oecd = keepOecdGuidelineForms(s);
			if (oecd != null)
				return oecd;

			// Canonical known standards into a single clean string
			String std;

			// EU Method C.x
			std = matchEuMethod(s);
			if (std != null)
				return std;

			// US EPA OPPTS
			std = matchEpaOppts(s);
			if (std != null)
				return std;

			// US EPA OPP
			std = matchEpaOpp(s);
			if (std != null)
				return std;

			// US EPA OTS
			std = matchEpaOts(s);
			if (std != null)
				return std;

			// ASTM E-xxxx-yy and drafts
			std = matchAstm(s);
			if (std != null)
				return std;

			// Japan CSCL family (Kanpogyo/Yakuhatsu/Kikyoku) and related notices
			std = matchJapanCscl(s);
			if (std != null)
				return std;

			// Publications / citations (leave in single tidy string)
			if (looksLikePublication(s)) {
				s = tidyCapitalization(s);
				return s;
			} else if (s.toLowerCase().contains("as below")) {
				return null;
			} else if (s.toLowerCase().contains("as mentioned below")) {
				return null;
			} else if (s.toLowerCase().contains("as per mentioned below")) {
				return null;
			} else if (s.toLowerCase().contains("refer below")) {
				return null;
			} else if (s.toLowerCase().contains("version / remarks")) {
				return null;
			} else if (s.toLowerCase().contains("no data")) {
				return null;
			} else if (s.toLowerCase().contains("other")) {
				return null;
			} else if (s.toLowerCase().contains("nc")) {
				return null;
			} else if (s.toLowerCase().contains("not reported")) {
				return null;
			} else {
				// Fallback: cleaned string
				s = tidyCapitalization(s);
				return s;
			}
		}

		public static String mapTestGuidelineLegacy(String raw) {
			if (raw == null || raw.trim().isEmpty())
				return raw;

			if (ExperimentalConstants.guidelineHashMapLegacy.containsKey(raw)) {
				return ExperimentalConstants.guidelineHashMapLegacy.get(raw);
			}
			
			return raw;
		}

		// --- Patterns ---
		 private static final Pattern OECD_GENERIC = Pattern.compile(
		         "\\bOECD\\s*(?:GUIDELINE|TG|TEST|TEST GUIDELINE|GUIDELINES TEST NO\\.?|NO\\.?|NO)\\s*(\\d{3}[A-Z]?)\\b",
		         Pattern.CASE_INSENSITIVE
		 );
		 
		private static final Pattern OECD_305 = Pattern
				.compile("(?i)\\bOECD\\s*Guideline\\s*305\\s*([A-E]|-?I{1,3})?\\b");


		private static final Pattern EU_METHOD = Pattern
				.compile("(?i)\\bEU\\s*Method\\s*C\\.?\\s*(\\d+)\\b(?:\\s*\\(([^)]+)\\))?");

		private static final Pattern EPA_OPPTS = Pattern
				.compile("(?i)\\b(?:US\\s*)?EPA\\s*OPPTS\\s*(\\d{3,4}\\.\\d{4})(?:\\s*\\(([^)]+)\\))?");

		private static final Pattern EPA_OPP = Pattern
				.compile("(?i)\\b(?:US\\s*)?EPA\\s*OPP\\s*(\\d{2,3}-\\d)\\b(?:\\s*\\(([^)]+)\\))?");

		private static final Pattern EPA_OTS = Pattern
				.compile("(?i)\\b(?:US\\s*)?EPA\\s*OTS\\s*(\\d{3}\\.\\d{4})(?:\\s*\\(([^)]+)\\))?");

		private static final Pattern OPP_LONE_CODE = Pattern
				.compile("(?i)^\\s*(165-4|72-6)\\b(?:\\s*\\(([^)]+)\\))?.*");

		private static final Pattern ASTM_E = Pattern.compile("(?i)\\bASTM\\s*(?:E[-\\s]*)?(\\d{3,4}-\\d{2})\\b");

		private static final Pattern ASTM_DRAFT_NO = Pattern
				.compile("(?i)\\bASTM\\s*(?:.*\\bDraft\\s*No\\.?\\s*(\\d+)\\b).*");

		// Japan CSCL signals
		private static final Pattern JAPAN_KAN_YAK_KIK = Pattern
				.compile("(?i)(Kanpogyo).{0,80}(Yakuhatsu).{0,80}(Kikyoku)");

		private static final Pattern JAPAN_0331_7 = Pattern.compile("(?i)(Yakushokuhatsu)\\s*0?331\\s*No\\.?\\s*7");

		private static final Pattern JAPAN_LAW117 = Pattern.compile("(?i)\\bLaw\\s*No\\.?\\s*117\\b");


		private static String keepOecdGuidelineForms(String s) {
			// Keep exactly “OECD Guideline 305”, “OECD Guideline 305-I”, “OECD
			// Guideline 305A…E”, etc.
			Matcher m = OECD_305.matcher(s);
			if (m.find()) {
				String suffix = m.group(1);
				if (suffix == null)
					return "OECD Guideline 305";
				String cleaned = suffix.toUpperCase(Locale.ROOT).replaceAll("\\s+", "");
				return "OECD Guideline 305" + cleaned;
			}

			// Other OECD Guideline entries like 203, 210, 319A/B
			m = OECD_GENERIC.matcher(s);
			if (m.find()) {
				String code = m.group(1).toUpperCase(Locale.ROOT);
				return "OECD Guideline " + code;
			}

			return null;
		}

		private static String matchEuMethod(String s) {
			Matcher m = EU_METHOD.matcher(s);
			if (!m.find())
				return null;
			String code = m.group(1);
			String title = m.group(2) != null ? (" (" + cleanTitle(m.group(2)) + ")") : "";
			return "EU Method C." + code + title;
		}

		private static String matchEpaOppts(String s) {
			Matcher m = EPA_OPPTS.matcher(s);
			if (!m.find())
				return null;
			String code = m.group(1);
			String title = m.group(2) != null ? (" (" + cleanTitle(m.group(2)) + ")") : "";
			return "US EPA OPPTS " + code + title;
		}

		private static String matchEpaOpp(String s) {
			Matcher m = EPA_OPP.matcher(s);
			if (m.find()) {
				String code = m.group(1);
				String title = m.group(2) != null ? (" (" + cleanTitle(m.group(2)) + ")") : "";
				return "US EPA OPP " + code + title;
			}
			// Lone codes like “165-4 Bioaccumulation in Fish”
			m = OPP_LONE_CODE.matcher(s);
			if (m.find()) {
				String code = m.group(1);
				String title = m.group(2) != null ? (" (" + cleanTitle(m.group(2)) + ")") : "";
				return "US EPA OPP " + code + title;
			}
			return null;
		}

		private static String matchEpaOts(String s) {
			Matcher m = EPA_OTS.matcher(s);
			if (!m.find())
				return null;
			String code = m.group(1);
			String title = m.group(2) != null ? (" (" + cleanTitle(m.group(2)) + ")") : "";
			return "US EPA OTS " + code + title;
		}

		private static String matchAstm(String s) {
			Matcher m = ASTM_E.matcher(s);
			if (m.find()) {
				String code = m.group(1).toUpperCase(Locale.ROOT).replaceAll("^-*", "");
				if (!code.startsWith("E"))
					code = "E" + code;
				return "ASTM " + code;
			}
			m = ASTM_DRAFT_NO.matcher(s);
			if (m.find()) {
				return "ASTM Draft No. " + m.group(1);
			}
			if (s.toUpperCase(Locale.ROOT).contains("ASTM")) {
				// generic ASTM reference
				return "ASTM (unspecified)";
			}
			return null;
		}

		private static String matchJapanCscl(String s) {
			if (JAPAN_KAN_YAK_KIK.matcher(s).find()) {
				return "Japan CSCL bioconcentration test (Kanpogyo No.5; Yakuhatsu No.615; 49 Kikyoku No.392)";
			}
			if (JAPAN_0331_7.matcher(s).find()) {
				return "Japan CSCL bioconcentration test (Yakushokuhatsu 0331 No.7)";
			}
			if (JAPAN_LAW117.matcher(s).find() || s.toLowerCase(Locale.ROOT).contains("law no. 117")
					|| s.toLowerCase(Locale.ROOT).contains("law 117")) {
				return "Japan Law No. 117 bioconcentration test";
			}
			// MITI / Japanese guideline generic mentions → compact label
			if (s.toLowerCase(Locale.ROOT).contains("miti") || s.toLowerCase(Locale.ROOT).contains("japan")
					|| s.toLowerCase(Locale.ROOT).contains("japanese guideline")) {
				return "Japan CSCL bioconcentration test";
			}
			return null;
		}

		
	}

	public class ResponseSiteFormatter {
		public static Set<String> unhandledSites = new HashSet<>();
		public static Set<String> badSites = new HashSet<>();

		private static String lookupEcotoxResponseSite(String site) {
			if (site == null) {
				return null;
			}

			String mappedSite = ExperimentalConstants.ecotoxResponseSiteMap.get(site);
			if (mappedSite == null) {
				mappedSite = ExperimentalConstants.ecotoxResponseSiteMap.get(site.toUpperCase(Locale.ROOT));
			}
			return mappedSite;
		}

		public static String normalizeResponseSite(String responseSite) {
			if (responseSite == null)
				return null;
			String s = responseSite.trim().toLowerCase();

			// For values that need to be converted, check for them first
			String mappedSite = lookupEcotoxResponseSite(s);
			if (mappedSite != null) {
				s = mappedSite.trim().toLowerCase();
			}

			// Clean and prep responseSite for iteration
			s = s.replace("(s)", "");
			s = s.replaceAll("\\s*\\+\\s*", " and ");
			s = s.replaceAll("\\s*&\\s*", " and ");
			s = s.replaceAll("\\s+", " ");
			s = s.replace("elimination described,\\s*", "");
			s = s.replaceAll(",\\s*residue 7 d post exp-?osure reported", "");
			s = s.replaceAll(",\\s*elimination.*", "");
			s = s.replaceAll("ana-?lyzed,", "");
			s = s.replaceAll("distri-?bution,", "");
			s = s.replaceAll(",?\\s*kinetic approach,?\\s*", "");
			s = s.replaceAll("\\d*\\.?\\d*\\s*%\\s*loss in 42 d", "");
			s = s.replaceAll("\\d*\\.?\\d*\\s*%\\s*loss after 42 d", "");
			s = s.replaceAll(",\\s*depuration.*", "");
			s = s.replaceAll("depuration.*,\\s*", "");
			s = s.replaceAll(",\\s*kinetic.*", "");
			s = s.replaceAll("elim.*, ", "");
			s = s.replaceAll(",\\s*elim.*", "");
			s = s.replaceAll(",\\s*test.*", "");
			s = s.replaceAll(",\\s*plateau.*", "");
			s = s.replaceAll("ana-?lyzed", "");
			s = s.replaceAll(",\\s*steady state.*", "");
			s = s.replaceAll(",\\s*equilibration.*", "");
			s = s.replace("to bcf", "");
			s = s.replaceAll(",\\s*plateau method", "");
			s = s.replaceAll("whole body\\s*,.*", "whole body");
			s = s.replaceAll("\\s*-\\s*", " minus ");
			s = s.replaceAll(",\\s*$", "");
			s = s.trim();

			// Compare cleaned string to explicitly allowed values
			// for (String key : ExperimentalConstants.responseSiteMap.keySet()) {
			// if (s.contains(key)) {
			// return ExperimentalConstants.responseSiteMap.get(key);
			// }
			// }
			if (ExperimentalConstants.responseSiteMap.keySet().contains(s)) {
				return ExperimentalConstants.responseSiteMap.get(s);
			}

			if (!unhandledSites.contains(s)) {
				unhandledSites.add(s);
				System.out.println("Unhandled response site value: " + s);
				return null;
			}

			return null;
		}

		public static String normalizeResponseSite(String responseSite, ExperimentalRecord er) {
			if (responseSite == null)
				return null;
			String s = responseSite.trim().toLowerCase();

			// For values that need to be converted, check for them first
			String mappedSite = lookupEcotoxResponseSite(s);
			if (mappedSite != null) {
				s = mappedSite.trim().toLowerCase();
			}

			// Clean and prep responseSite for iteration
			s = s.replace("(s)", "");
			s = s.replaceAll("\\s*\\+\\s*", " and ");
			s = s.replaceAll("\\s*&\\s*", " and ");
			s = s.replaceAll("\\s+", " ");
			s = s.replace("elimination described,\\s*", "");
			s = s.replaceAll(",\\s*residue 7 d post exp-?osure reported", "");
			s = s.replaceAll(",\\s*elimination.*", "");
			s = s.replaceAll("ana-?lyzed,", "");
			s = s.replaceAll("distri-?bution,", "");
			s = s.replaceAll(",?\\s*kinetic approach,?\\s*", "");
			s = s.replaceAll("\\d*\\.?\\d*\\s*%\\s*loss in 42 d", "");
			s = s.replaceAll("\\d*\\.?\\d*\\s*%\\s*loss after 42 d", "");
			s = s.replaceAll(",\\s*depuration.*", "");
			s = s.replaceAll("depuration.*,\\s*", "");
			s = s.replaceAll(",\\s*kinetic.*", "");
			s = s.replaceAll("elim.*, ", "");
			s = s.replaceAll(",\\s*elim.*", "");
			s = s.replaceAll(",\\s*test.*", "");
			s = s.replaceAll(",\\s*plateau.*", "");
			s = s.replaceAll("ana-?lyzed", "");
			s = s.replaceAll(",\\s*steady state.*", "");
			s = s.replaceAll(",\\s*equilibration.*", "");
			s = s.replace("to bcf", "");
			s = s.replaceAll(",\\s*plateau method", "");
			s = s.replaceAll("whole body\\s*,.*", "whole body");
			s = s.replaceAll("\\s*-\\s*", " minus ");
			s = s.replaceAll(",\\s*$", "");
			s = s.trim();

			// Compare cleaned string to explicitly allowed values
			// for (String key : ExperimentalConstants.responseSiteMap.keySet()) {
			// if (s.contains(key)) {
			// return ExperimentalConstants.responseSiteMap.get(key);
			// }
			// }
			if (ExperimentalConstants.responseSiteMap.keySet().contains(s)) {
				return ExperimentalConstants.responseSiteMap.get(s);
			}

			boolean badHandled = handleBadResponseSites(s, er);
			if (!badHandled && !unhandledSites.contains(s)) {
				unhandledSites.add(s);
				//                System.out.println("Unhandled response site value: " + s);
			} else if (badHandled && !badSites.contains(s)) {
				badSites.add(s);
				//                System.out.println("Bad response site value handled: " + s);
			}

			return null;
		}

		public static String handleEcotoxComments(String site, String comment) {
			if (site == null || site.isEmpty()) {
				return null;
			}
			String responseSite = site;
			if (comment.toLowerCase().contains("site")) {
				String startMarker = "SITE/";
				String endMarker = "//";

				int start = comment.indexOf(startMarker);
				int end = comment.indexOf(endMarker, start + startMarker.length());

				if (start != -1 && end != -1 && end > start) {
					String extracted = comment.substring(start + startMarker.length(), end);
					// System.out.println(extracted);
					String[] sites = extracted.split(",");
					responseSite = "";
					for (String s : sites) {
						String mappedSite = lookupEcotoxResponseSite(s.trim());
						responseSite += (mappedSite != null ? mappedSite : s.trim()) + ", ";
					}
					responseSite = responseSite.substring(0, responseSite.length() - 2);
				}
			}
			// Other cases:
			// REPORTED AS SOFT PART (leave as is)
			// VISCERAL MASS (leave as is)
			// FAT BODIES (leave as is)
			// LEAF CONCENTRATION FACTOR (leave as is)
			// HEAD SECTION (leave as is)
			// SUBCELLULAR DISTRIBUTION (leave as is)
			// VISCERAL SAC (RESIDUE) (leave as is)
			// INTERIOR (leave as is)
			// EXCLUDING HEAD AND INTERNAL ORGANS (handle)
			else if (comment.equals("EXCLUDING HEAD AND INTERNAL ORGANS")) {
				responseSite += " minus head and internal organs";
			}
			// EDIBLE (handle)
			else if (comment.equals("EDIBLE")) {
				responseSite = "edible portion";
			}
			// NONEDIBLE (handle)
			else if (comment.equals("NONEDIBLE")) {
				responseSite = "non-edible portion";
			}
			// WITHOUT GONADS (handle)
			else if (comment.equals("WITHOUT GONADS")) {
				responseSite += " minus gonads";
			}
			// FLESH (handle?)
			else if (comment.equals("FLESH")) {
				responseSite = "flesh";
			}
			// NON-EDIBLE PARTS (handle)
			else if (comment.equals("NON-EDIBLE PARTS")) {
				responseSite = "non-edible portion";
			}
			// HEAD, FINS AND VISCERA (handle)
			else if (comment.equals("HEAD, FINS AND VISCERA")) {
				responseSite = "head, fins, and viscera";
			}
			// HEAD, FINS, VISCERA (handle)
			else if (comment.equals("HEAD, FINS, VISCERA")) {
				responseSite = "head, fins, and viscera";
			}
			// SUBMERGED POSITION (leave as is)
			// INTEGUMENT (handle?)
			else if (comment.equals("INTEGUMENT")) {
				responseSite = "skin";
			}
			// OIL LAYER (handle?)
			else if (comment.equals("OIL LAYER")) {
				responseSite = "skin";
			}
			// SKELETON (leave as is)
			// LIVER CELLS (leave as is)
			return responseSite;
		}
	}

	public static boolean handleBadResponseSites(String responseSite, ExperimentalRecord er) {
		String s = responseSite.toLowerCase();
		String endpoint = er.property_name;
		if (endpoint != null) {
			endpoint = endpoint.toLowerCase();
		} else {
			endpoint = "";
		}
		boolean handled = false;
		// Clean out bad records based on data in this column
		if (s.contains("fu calc") || s.contains("extrapolation")) {
			er.keep = false;
			er.updateReason("Extrapolated value from fU calculation");
			handled = true;
		}
		if (s.contains("metabolite")) {
			er.keep = false;
			er.updateReason("Chemical metabolite used");
			handled = true;
		}
		if (s.contains("log kow") && !endpoint.equals(ExperimentalConstants.strLogKOW)) {
			er.keep = false;
			er.updateReason("Wrong endpoint");
			handled = true;
		}
		if (s.contains("calculation") || s.contains("calculated") || s.contains("bcf model")) {
			er.keep = false;
			er.updateReason("Calculated value");
			handled = true;
		}
		if (s.equals(
				"based on 14c determinations and not on measurement of actual test substance concentrations in fish tissue")) {
			er.keep = false;
			er.updateReason("Calculated value");
			handled = true;
		}
		if ((s.contains("bmf") || s.contains("biomagnification factor"))
				&& !endpoint.equals(ExperimentalConstants.strBMF)) {
			er.keep = false;
			er.updateReason("Wrong endpoint");
			handled = true;
		}
		if (s.contains("bioaccumulation factor") && !endpoint.equals(ExperimentalConstants.strBAF)) {
			er.keep = false;
			er.updateReason("Wrong endpoint");
			handled = true;
		}
		if (s.contains("literature")) {
			er.keep = false;
			er.updateReason("Literature value, not experimental value reported");
			handled = true;
		}
		if (s.contains("depuration")) {
			er.keep = false;
			er.updateReason("Wrong endpoint");
			handled = true;
		}
		if (s.contains("growth corrected dietary")) {
			er.keep = false;
			er.updateReason("Wrong endpoint");
			handled = true;
		}
		if (s.contains("fu = 1")) {
			er.keep = false;
			er.updateReason("Extrapolated value from fU calculation");
			handled = true;
		}
		if (s.equals("read minus across to structural analogues")) {
			er.keep = false;
			er.updateReason("Extrapolated from read-across to structural analogues");
			handled = true;
		}
		if (s.contains("radioactivity") || s.contains("radioacitivity") || s.contains("rdioactivity")
				|| s.contains("radiolabelled")) {
			er.keep = false;
			er.updateReason("Radioactivity measured, not actual test substance concentrations in fish tissue");
			handled = true;
		}
		return handled;
	}

	public static void main(String[] args) {
		BCFUtilities b = new BCFUtilities();
		b.ParseBCFSources();
		// TestGuidelineFormatter.test(args);
	}

}
