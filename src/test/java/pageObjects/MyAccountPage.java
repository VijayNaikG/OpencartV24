package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage
{
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath="//h2[contains(text(),'My Account')]")
	WebElement HLMyAccount;
	
	@FindBy (xpath="//div[@class='list-group']//a[contains(text(),'Logout')]")
	WebElement LnkLogout;
	
	public boolean VerifyMyAccount()
	{
		try
		{
		return(HLMyAccount.isDisplayed());
		}
		catch (Exception e)
		{
			return false;
		}
		
	}
	
	public void ClickLogout()
	{
		LnkLogout.click();
		
	}
}
