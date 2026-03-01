package Utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;

public class ExcelReader {
	public static String excelPath = "./src/test/resources/Summary.xlsx";

	public static int getIntValue(String sheetName, String key) {
		try (Workbook workbook = WorkbookFactory.create(new FileInputStream(new File(excelPath)))) {
			Sheet sheet = workbook.getSheet(sheetName);
			for (Row row : sheet) {
				if (row.getCell(0).getStringCellValue().equalsIgnoreCase(key)) {
					return (int) row.getCell(1).getNumericCellValue();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return -1;
	}

	public static List<String> getRecurringDreams(String sheetName) {
		List<String> dreams = new ArrayList<>();
		try (Workbook workbook = WorkbookFactory.create(new FileInputStream(new File(excelPath)))) {
			Sheet sheet = workbook.getSheet(sheetName);
			for (Row row : sheet) {
				Cell key = row.getCell(0);
				if (key != null && key.getStringCellValue().equalsIgnoreCase("RecurringDreams")) {
					Cell val = row.getCell(1);
					String[] items = val.getStringCellValue().split(",");
					for (String item : items) {
						dreams.add(item.trim().toLowerCase());
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dreams;
	}
}
