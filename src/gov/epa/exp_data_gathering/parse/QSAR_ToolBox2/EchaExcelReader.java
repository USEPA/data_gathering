package gov.epa.exp_data_gathering.parse.QSAR_ToolBox2;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class EchaExcelReader {
	
	public static class EchaChemical {
	    public String name;
	    public String ecNumber;
	    public String casNumber;
	    public String overviewLink;

	    public EchaChemical() {}

	    public EchaChemical(String name, String ecNumber, String casNumber, String overviewLink) {
	        this.name = name;
	        this.ecNumber = ecNumber;
	        this.casNumber = casNumber;
	        this.overviewLink = overviewLink;
	    }
	}
	

    public static List<EchaChemical> readEchaChemicalsFromExcel(String excelPath) {
        List<EchaChemical> chemicals = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // first sheet
            boolean firstRow = true;

            int nameCol = -1;
            int ecCol = -1;
            int casCol = -1;
            int linkCol = -1;

            for (Row row : sheet) {
                if (firstRow) {
                    // Read header row
                    for (Cell cell : row) {
                        String header = cell.getStringCellValue().trim();
                        if (header.equalsIgnoreCase("Name")) {
                            nameCol = cell.getColumnIndex();
                        } else if (header.equalsIgnoreCase("EC Number")) {
                            ecCol = cell.getColumnIndex();
                        } else if (header.equalsIgnoreCase("CAS Number")) {
                            casCol = cell.getColumnIndex();
                        } else if (header.toLowerCase().contains("link to substance")) {
                            linkCol = cell.getColumnIndex();
                        }
                    }
                    firstRow = false;
                    continue;
                }

                if (row == null) {
                    continue;
                }

                EchaChemical chem = new EchaChemical();
                chem.name = getCellValueAsString(row.getCell(nameCol));
                chem.ecNumber = getCellValueAsString(row.getCell(ecCol));
                chem.casNumber = getCellValueAsString(row.getCell(casCol));
                chem.overviewLink = getCellValueAsString(row.getCell(linkCol));

                if ((chem.name != null && !chem.name.isBlank()) ||
                    (chem.ecNumber != null && !chem.ecNumber.isBlank()) ||
                    (chem.casNumber != null && !chem.casNumber.isBlank())) {
                    chemicals.add(chem);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return chemicals;
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return null;
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                double val = cell.getNumericCellValue();
                if (val == (long) val) {
                    return String.valueOf((long) val);
                }
                return String.valueOf(val);
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return cell.getStringCellValue().trim();
                } catch (Exception e) {
                    try {
                        return String.valueOf(cell.getNumericCellValue());
                    } catch (Exception ex) {
                        return cell.getCellFormula();
                    }
                }
            default:
                return null;
        }
    }
}