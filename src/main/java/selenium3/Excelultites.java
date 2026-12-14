package selenium3;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelultites {
	
private static Workbook workbook;
	
	private static Sheet sheet;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	public static  void 	logical(String filepath,String sheetname)		{
		
		FileInputStream file=new FileInputStream(filepath);
		XSSFWorkbook work = new XSSFWorkbook(file);
		work.getSheet(sheetname);
		
		public static void Str
		
}
	}
