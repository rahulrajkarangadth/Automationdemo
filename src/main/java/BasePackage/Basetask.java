package BasePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class Basetask {
	
	public static WebDriver driver;
	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.houseofem5.com/");
		driver.manage().window().maximize();
	}
	@AfterClass
	public void tearDown() {
		driver.close();
	}

}
