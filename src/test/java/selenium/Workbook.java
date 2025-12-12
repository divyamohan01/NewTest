package selenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Workbook {
	public static int add(String data1, int d1) {
		return d1;
	
	}
	
	public static void main (String[] args) throws IOException {
		
		FileInputStream file =new FileInputStream("C:\\Users\\umash\\eclipse-workspace\\selenium\\testdata\\Data_01.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int row = sheet.getLastRowNum();
		
		int totalcell = sheet.getRow(0).getLastCellNum();		
		System.out.println("Total no of rows:" +row);
		
		System.out.println("Total no of cell:"+totalcell);
		
		for(int r =0; r <= row; r++) {
			XSSFRow currentrow = sheet.getRow(r);
			
			for(int c=0; c<totalcell; c++) {
				
				XSSFCell cell = currentrow.getCell(c);
				System.out.print(cell.toString()+ "\t");
							
			}
			System.out.println();
			
		}
		
		workbook.close();
		file.close();
		
		
		FileOutputStream outfile = new FileOutputStream("C:\\Users\\umash\\eclipse-workspace\\selenium\\testdata\\Data_02.xlsx");
		XSSFWorkbook outwk = new XSSFWorkbook();
		
		XSSFSheet sh = outwk.createSheet("Data2");
		XSSFRow r1 = sh.createRow(0);
		r1.createCell(0).setCellValue("Java");
		r1.createCell(1).setCellValue("phython");
		r1.createCell(2).setCellValue("selenium");
		
		XSSFRow r2 = sh.createRow(1);
		r2.createCell(0).setCellValue("ABC");
		r2.createCell(1).setCellValue("ZYX");
		r2.createCell(2).setCellValue("SEL");
		
		outwk.write(outfile);
		outwk.close();
		outfile.close();
			
	}

}
