package dataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel File --->Workbook---->Sheets---->Rows----->Cells

public class WritingDynamicDataIntoExcel2 {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\testdata1\\myfile_Dynamic.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("DynamicData");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter how many rows?");
		
		int noofRows = sc.nextInt();
		
       System.out.println("Enter how many cells?");
		
		int noofcells = sc.nextInt();
		
		 for (int r=0;r<=noofRows;r++) //rows
	        {
	        
	        	XSSFRow currentRow = sheet.createRow(r);
	        	
	        	for (int c=0;c<noofcells;c++) //columns or cells
	        	{
	        		XSSFCell cell = currentRow.createCell(c);
	        		cell.setCellValue(sc.next());
	        	}
	        	System.out.println();
	        }
		
		
		workbook.write(file);
		
		workbook.close();
		
		file.close();
		
		System.out.println("File created.......");
	}

}
