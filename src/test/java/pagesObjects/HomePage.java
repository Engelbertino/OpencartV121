package pagesObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage  extends BasePage{

	WebDriver driver;
	
	 public HomePage(WebDriver driver) {
	
		 super(driver);
	}
	 
@FindBy(xpath = "//span[normalize-space()='My Account']")
WebElement linkMyaccount;

@FindBy(xpath = "//a[normalize-space()='Register']")
WebElement linkRegister;

@FindBy(linkText ="Login")   // Login link added in steps
WebElement linktText;

public void clickMyaccount() 
{
	linkMyaccount.click();
}

public void clickRegister()
{
	linkRegister.click();
}

public void clickLogin()
{
	linktText.click();
}
	
	
}
