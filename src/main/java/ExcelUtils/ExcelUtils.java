package ExcelUtils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	public static int rowcount(String file,String Sheet) throws Exception  {
		try {
			FileInputStream fi = new FileInputStream(file);
			XSSFWorkbook wb = new XSSFWorkbook(fi);
			return wb.getSheet(Sheet).getLastRowNum();
		} catch (FileNotFoundException e) {
			return 0;
		}
		
	}
	public static String getcellvalues(String file,String sheet, int r, int c) {
		try {
			FileInputStream fi = new FileInputStream(file);
			XSSFWorkbook wb = new XSSFWorkbook(fi);
			XSSFCell cell = wb.getSheet(sheet).getRow(r).getCell(c);
//			System.out.println(cell.getCellType());
//			System.out.println(CellType.STRING);
			if(cell.getCellType()==CellType.STRING) {
				return cell.getStringCellValue();
			}
			else{
				return cell.getRawValue();
			}
		}catch(Exception e) {
			return "";
		}
	}

}
