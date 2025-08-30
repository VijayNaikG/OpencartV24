package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage
{
	public AccountRegistrationPage(WebDriver driver) 
	{
		super(driver);
	}

	
	@FindBy(xpath="//input[@name='firstname']")
	WebElement txtFirstName;
	
	@FindBy(xpath="//input[@name='lastname']")
	WebElement txtLastName;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@name='telephone']")
	WebElement txtPhoneNo;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@name='confirm']")
	WebElement txtConfirmPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement cleckAgree;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement btnContinue;
	
	
	public void enterFirstName(String name)
	{
		txtFirstName.sendKeys(name);
	}
	
	public void enterLastName(String lastName)
	{
		txtLastName.sendKeys(lastName);
	}
	
	public void enterEmail(String mail)
	{
		txtEmail.sendKeys(mail);
	}
	
	public void enterPhoneNO(String phn)
	{
		txtPhoneNo.sendKeys(phn);
	}
	
	public void clickAgree()
	{
		cleckAgree.click();
	}
	
	public void enterPassword(String pwd)
	{
		txtPassword.sendKeys(pwd);
	}
	
	public void enterConfirmPassword(String pwd)
	{
		txtConfirmPassword.sendKeys(pwd);
	}
	
	public void clickContinue()
	{
		btnContinue.click();
	}

}
