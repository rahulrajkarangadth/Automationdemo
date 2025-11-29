package TestPackage;

import org.testng.annotations.Test;

import BasePackage.BaseFblogin;
import ExcelUtils.ExcelUtils;
import PagePackage.PageFblogin;

public class TestFblogin extends BaseFblogin{
	@Test
	public void test() throws Exception {
		PageFblogin fb = new PageFblogin(driver);
		String file ="C:\\Users\\RAHUL\\OneDrive\\Documents\\driven.xlsx";
		String sheet = "Sheet1";
		int countrow = ExcelUtils.rowcount(file, sheet);
		System.out.println(countrow);
		for(int i=0;i<=countrow;i++) {
			String user = ExcelUtils.getcellvalues(file, sheet, countrow, 0);
			System.out.println(user);
			String passwrd = ExcelUtils.getcellvalues(file, sheet, countrow, 1);
			System.out.println(passwrd);
			fb.setvalues(user, passwrd);
			fb.submit();
		}
		
	}

}
