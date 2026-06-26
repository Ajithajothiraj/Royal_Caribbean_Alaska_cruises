package Utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.*;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils {

    public static FileInputStream fi;
    public static FileOutputStream fo;
    public static XSSFWorkbook workbook;
    public static XSSFSheet sheet;
    public static XSSFRow row;
    public static XSSFCell cell;

    public static Random rand = new Random();

    
    static String path = System.getProperty("user.dir")
            + "\\src\\test\\resources\\TestData\\MiniProjectExcecutionOutput.xlsx";

    static String sheetName = "Sheet1";

    
    public static void loadExcel() {

        try {
            fi = new FileInputStream(path);
            workbook = new XSSFWorkbook(fi);
            sheet = workbook.getSheet(sheetName);
            fi.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

  

public static int getRowCount() {
        return sheet.getLastRowNum();
    }


  
  
    public static void writeDataIntoExcel(
            List<String> months,
            String destination,
            String departure,
            String nights,
            String result) {

        try {

            fi = new FileInputStream(path);
            workbook = new XSSFWorkbook(fi);
            sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
              sheet = workbook.createSheet(sheetName);
             }

            fi.close();

int lastRow = sheet.getLastRowNum();


if (lastRow == 0 && sheet.getRow(0) == null) {
    lastRow = 0;
} else {
    lastRow = lastRow + 1;
}

row = sheet.createRow(lastRow);

           

            
            for (int i = 0; i < 4; i++) {

                if (months != null && i < months.size()) {
                    row.createCell(i).setCellValue(months.get(i));
                } else {
                    row.createCell(i).setCellValue(""); 
                }
            }

           
            row.createCell(4).setCellValue(destination); 
            row.createCell(5).setCellValue(departure);   
            row.createCell(6).setCellValue(nights);     
            row.createCell(7).setCellValue(result);     

            fo = new FileOutputStream(path);
            workbook.write(fo);

            workbook.close();
            fo.close();

            System.out.println("Data written correctly");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Close Excel
    public static void closeExcel() {


	    try {
	        if (workbook != null) {
	            workbook.close();
	        }
	        if (fi != null) {
	            fi.close();
	        }
	    } 	catch (Exception e) {
	        e.printStackTrace();
	    }

    }
}