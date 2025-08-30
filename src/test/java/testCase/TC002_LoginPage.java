package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginPage extends BaseClass
{
	
	


    
	@Test(groups= {"Sanity","Master"})
	public void Login_Account() 
	{
		logger.info("**** Starting of TC001_AccountRegistrationTest ****");
		
		
		try
		{
		//home page
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickOnLogin();
		
		
		//login page
		LoginPage lp = new LoginPage(driver);
	
		lp.EnterEmail(p.getProperty("email"));
		lp.EnterPasswoed(p.getProperty("password"));
		lp.ClickLogin();
		
		
		//myaccount page
		MyAccountPage ap = new MyAccountPage(driver);
		boolean tragetPage = ap.VerifyMyAccount();
		
		Assert.assertEquals(tragetPage, true);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("**** finshing of TC001_AccountRegistrationTest ****");
	
	}
}
