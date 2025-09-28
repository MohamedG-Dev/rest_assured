package learning.excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {

	public static void main(String[] args) throws IOException {
		List<String> dataList = getDataFromExcel("Add Profile");
		for (String string : dataList) {
			System.out.println(string);
		}
	}

	public static List<String> getDataFromExcel(String testcaseName) throws IOException {
		List<String> dataList = new ArrayList<>();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/resources/excelData/excelDemoData.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		int sheetsLength = workbook.getNumberOfSheets();
		for (int i = 0; i < sheetsLength; i++) {
			if (workbook.getSheetAt(i).getSheetName().equalsIgnoreCase("testdata")) {
				XSSFSheet sheet = workbook.getSheetAt(i);
				Iterator<Row> rows = sheet.iterator();
				Row firstRow = rows.next();
				Iterator<Cell> cells = firstRow.cellIterator();
				int colIndex = 0;
				int k = 0;
				while (cells.hasNext()) {
					Cell value = cells.next();
					if (value.getStringCellValue().equalsIgnoreCase("TestCase")) {
						colIndex = k;
						break;
					}
					k++;
				}
				System.out.println(colIndex);

				// fetching the desired rows entire data
				while (rows.hasNext()) {
					Row row = rows.next();
					if (row.getCell(colIndex).getStringCellValue().equalsIgnoreCase(testcaseName)) {
						// fetch all the data from the current row
						Iterator<Cell> currentRowCells = row.cellIterator();
						while (currentRowCells.hasNext()) {
							Cell cellvalue = currentRowCells.next();
							if (cellvalue.getCellType() == CellType.STRING)
								dataList.add(cellvalue.getStringCellValue());
							else if (cellvalue.getCellType() == CellType.NUMERIC)
								dataList.add(NumberToTextConverter.toText(cellvalue.getNumericCellValue()));
						}
					}
				}
			}
		}
		workbook.close();
		return dataList;
	}

	public static Map<String, String> fetchTestData(String sheetName, String testcaseName) {
		Map<String, String> map = new HashMap<>();
		try {
			FileInputStream fis = new FileInputStream(
					System.getProperty("user.dir") + "/src/main/resources/excelData/excelDemoData.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook(fis);
			XSSFSheet sheet = workbook.getSheet(sheetName);
			if (sheet == null) {
				workbook.close();
				throw new Exception("Invalid Sheet Name!!!!!!");
			}

			// Read Header row i.e. column names row
			Row headerRow = sheet.getRow(0);
			int colcount = headerRow.getLastCellNum();

			// fetch the column index of TestCaseName column
			int k = 0, colindex = 0;
			Iterator<Cell> cols = headerRow.cellIterator();
			while (cols.hasNext()) {
				Cell cell = cols.next();
				if (cell.getStringCellValue().equalsIgnoreCase("TestCaseName")) {
					colindex = k;
					break;
				}
				k++;
			}
			System.out.println("the column index for the TestCaseName Column is:" + colindex);

			// fetch the Row data
			Iterator<Row> rows = sheet.rowIterator();
			// skip the header row
			rows.next();
			while (rows.hasNext()) {
				Row row = rows.next();
				if (row.getCell(colindex).getStringCellValue().equalsIgnoreCase(testcaseName)) {
					// fetch all the data from the current row
					for (int i = 0; i < colcount; i++) {
						Cell headerCell = headerRow.getCell(i);
						Cell currentRowCell = row.getCell(i);
						String key = headerCell.getStringCellValue();
						String value = "";
						if (currentRowCell != null) {
							switch (currentRowCell.getCellType()) {
							case STRING:
								value = currentRowCell.getStringCellValue();
								break;
							case NUMERIC:
								value = NumberToTextConverter.toText(currentRowCell.getNumericCellValue());
								break;
							case BOOLEAN:
								value = String.valueOf(currentRowCell.getBooleanCellValue());
								break;
							default:
								value = "";
							}
						}
						map.put(key, value);
					}
					break;
				}
			}
			workbook.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return map;
	}
}
