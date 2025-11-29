package PagePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageFblogin {

WebDriver driver;

@FindBy(xpath="//input[@id='email']")
WebElement email;

@FindBy(xpath="//input[@id='pass']")
WebElement pass;

@FindBy(xpath="//button[@name='login']")
WebElement login;

	public PageFblogin(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void setvalues(String username,String password) {
		email.sendKeys(username);
		pass.sendKeys(password);
	}
	public void submit() {
		login.click();
	}

}
