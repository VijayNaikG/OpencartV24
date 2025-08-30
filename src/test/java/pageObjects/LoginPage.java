package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage
{
	public LoginPage(WebDriver driver)
	{
		super(driver);
		PageFactory.initElements( driver,this);
	}
	
	@FindBy (xpath="//input[@id='input-email']")
	WebElement txtEmail;
	
	@FindBy (xpath="//input[@name='password']")
	WebElement txtpwd;
	
	@FindBy (xpath="//input[@type='submit']")
	WebElement btnlogin;
	
	
	public void EnterEmail(String email)
	{
		txtEmail.sendKeys(email);
	}
	
	public void EnterPasswoed(String pwd)
	{
		txtpwd.sendKeys(pwd);
	}
	
	public void ClickLogin()
	{
		btnlogin.submit();
	}

}
