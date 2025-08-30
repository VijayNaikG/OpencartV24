package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage
{
	public HomePage(WebDriver driver) 
	{
		super(driver);
		PageFactory.initElements( driver,this);
	}
	
	@FindBy(xpath= "//span[contains(text(),'My Account')]") 
	WebElement LnkMyaccount;
	
	@FindBy(xpath="//a[contains(text(),'Register')]")
	WebElement LnkRegister;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[contains(text(),'Login')]")
	WebElement LnkLogin;
	
	public void clickMyaccount()
	{
		LnkMyaccount.click();
	}
	
	public void clickRegister()
	{
		LnkRegister.click();
	}
	
	public void clickOnLogin()
	{
		LnkLogin.click();
	}

}
