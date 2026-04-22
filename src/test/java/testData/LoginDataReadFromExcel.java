package testData;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
public class LoginDataReadFromExcel {

//	 public List<HashMap<String, String>> getDataLoginData(String filePath, String sheetName) throws IOException {
//
//	        List<HashMap<String, String>> dataList = new ArrayList<>();
//
//	        FileInputStream fis = new FileInputStream(filePath);
//	        XSSFWorkbook workbook = new XSSFWorkbook(fis);
//	        XSSFSheet sheet = workbook.getSheet(sheetName);
//
//	        DataFormatter formatter = new DataFormatter(); // 🔥 KEY FIX
//
//	        Row headerRow = sheet.getRow(0);
//	        int rowCount = sheet.getPhysicalNumberOfRows();
//	        int colCount = headerRow.getPhysicalNumberOfCells();
//
//	        for (int i = 1; i < rowCount; i++) {
//
//	            Row row = sheet.getRow(i);
//	            HashMap<String, String> map = new HashMap<>();
//
//	            for (int j = 0; j < colCount; j++) {
//
//	                String key = formatter.formatCellValue(headerRow.getCell(j));
//	                String value = formatter.formatCellValue(row.getCell(j));
//
//	                map.put(key, value);
//	            }
//
//	            dataList.add(map);
//	        }
//
//	        workbook.close();
//	        return dataList;
//	    }
	 

	    public static Object[][] getLoginData() throws IOException {

	        String path = System.getProperty("user.dir")
	                + "\\src\\test\\java\\testData\\FaceBookLogin.xlsx";

	        FileInputStream fis = new FileInputStream(path);
	        Workbook workbook = WorkbookFactory.create(fis);
	        Sheet sheet = workbook.getSheet("Login");

	        DataFormatter formatter = new DataFormatter();

	        Row headerRow = sheet.getRow(0);
	        int rowCount = sheet.getPhysicalNumberOfRows();
	        int colCount = headerRow.getPhysicalNumberOfCells();

	        List<Object[]> data = new ArrayList<>();

	        for (int i = 1; i < rowCount; i++) {

	            Row row = sheet.getRow(i);
	            HashMap<String, String> map = new HashMap<>();

	            for (int j = 0; j < colCount; j++) {

	                String key = formatter.formatCellValue(headerRow.getCell(j))
	                        .trim()
	                        .toLowerCase();   // 🔥 FIX

	                String value = formatter.formatCellValue(row.getCell(j));

	                map.put(key, value);
	            }

	            data.add(new Object[]{map});
	        }

	        workbook.close();

	        return data.toArray(new Object[0][0]);
	    }
	
}
