package com.hospital.utils;
 
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
 
public class ExcelUtils {
	private static final String FILE_PATH = "C:\\Users\\ayyappa.raju\\eclipse-workspace\\openmrs\\src\\test\\resources\\testdata\\TestData.xlsx";
 
    private static Workbook workbook;
    private static Sheet sheet;
 
    public static void setExcelFile() throws IOException {
        FileInputStream excelFile = new FileInputStream(FILE_PATH);
        workbook = new XSSFWorkbook(excelFile);
        sheet = workbook.getSheet("Sheet1");
    
    }
    
    public static void setExcelFile1() throws IOException {
        FileInputStream excelFile = new FileInputStream(FILE_PATH);
        workbook = new XSSFWorkbook(excelFile);
        sheet = workbook.getSheet("Sheet2");
    
    }
    public static String getCellData(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);
        Cell cell = row.getCell(colNum);
        return cell.toString().trim(); 
        //return cell.getStringCellValue().trim();
    }
 
   
}