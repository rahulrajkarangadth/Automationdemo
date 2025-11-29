package PagePackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class PageTask {
	
WebDriver driver;

@FindBy(xpath="(//*[text()='Login'])[3]")
WebElement loginbutton;

@FindBy(xpath="//*[@id='CustomerEmail']")
WebElement email;

@FindBy(xpath="//*[@id='CustomerPassword']")
WebElement pass;

@FindBy(xpath="//*[@value='Sign In']")
WebElement signin;

@FindBy(xpath="(//*[text()='Collections'])[1]")
WebElement collections;

@FindBy(xpath="//*[text()=' Shop All Perfumes ']")
WebElement shopallperfumes;

@FindBy(xpath="//*[@class='boost-sd__sorting']/button")
WebElement sort;

@FindBy(xpath="//*[@class='boost-sd__sorting']/button/span")
WebElement sortchange;

@FindBy(xpath="//*[@id='sort-option-1']")
WebElement new_arrivals;

@FindBy(xpath="(//*[@class='boost-sd__product-image-wrapper   boost-sd__product-image-wrapper--natural'])[1]")
WebElement firstproduct;

@FindBy(xpath="(//*[@class='boost-sd__product-image-wrapper   boost-sd__product-image-wrapper--natural'])[1]/div[2]/button")
WebElement addtocart;

@FindBy(xpath="//*[@id='mu-checkout-button']/span/span")
WebElement checkout;

@FindBy(xpath="(//*[@class='mu-cursor-pointer'])[2]")
WebElement checkoutclosebutton;

@FindBy(xpath="//*[@class='velaLogo']/a/div/div")
WebElement homepage;

@FindBy(xpath="//*[@title='Yearly Sample Subscription']")
WebElement yearlysample;

@FindBy(xpath="//*[@id='AddToCartText']")
WebElement addtocarttext;

@FindBy(xpath="//*[@id='monster-cart-wrapper']")
WebElement screenshot;

	public PageTask(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void verification_title() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		String title=driver.getTitle();
		String acttitle ="Best Body Perfume Brand for Men and Women Online in India – House of EM5";
		Assert.assertEquals(title, acttitle);
	}
	public void login(String emailid,String password) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		loginbutton.click();
		email.sendKeys(emailid);
		pass.sendKeys(password);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", signin);
		js.executeScript("arguments[0].click()", signin);
	}
	public void verification_currenturl() {
		String url = driver.getCurrentUrl();
		String expurl="https://www.houseofem5.com/account";
		Assert.assertEquals(url, expurl);
	}
	public void collections_all()  {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		try {
			Actions act = new Actions(driver);
			act.moveToElement(collections).perform();
			Thread.sleep(500);
			shopallperfumes.click();
		} catch (InterruptedException e) {
			System.out.println("Error");
		}
	}
	public void sort_option(String optionnumber) throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		sort.click();
		driver.findElement(By.xpath("//*[@id='sort-option-"+optionnumber+"']")).click();
		Thread.sleep(500);
	}
	public void new_Arrivals() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='boost-sd__sorting-button']")));
		Thread.sleep(500);
		js.executeScript("arguments[0].scrollIntoView(true)", sort);
		js.executeScript("arguments[0].click()", sort);
		Thread.sleep(800);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='sort-option-1']")));
		js.executeScript("arguments[0].scrollIntoView(true)", new_arrivals);
		js.executeScript("arguments[0].click()", new_arrivals);
		Thread.sleep(500);
		Actions act = new Actions(driver);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@class='boost-sd__product-image-wrapper   boost-sd__product-image-wrapper--natural'])[1]")));
		act.moveToElement(firstproduct).perform();
		addtocart.click();
	}
	public void closecheckout() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		checkoutclosebutton.click();
	}
	public void homepage() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", homepage);
		js.executeScript("arguments[0].click()", homepage);
	}
	public void collection_yearlysample() throws Exception {
		Actions act = new Actions(driver);
		act.moveToElement(collections).perform();
		Thread.sleep(400);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", yearlysample);
		js.executeScript("arguments[0].click()", yearlysample);
	}
	public void addtocartyearlysample() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", addtocarttext);
		js.executeScript("arguments[0].click()", addtocarttext);
		Thread.sleep(800);
	}
	public void capture_Screenshot_Cart() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		File m = screenshot.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(m, new File("C:\\Users\\RAHUL\\Downloads\\checkoutscreenshot.png"));
		
	}



}
