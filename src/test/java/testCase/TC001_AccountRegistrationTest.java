package testCase;

import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass
{
	@Test(groups = {"Regression","Master"})
	public void Verify_Account_Registration()
	{
		logger.info("**** Starting of TC001_AccountRegistrationTest ****");
		
		try
		{
		HomePage hp = new HomePage(driver);
		
		hp.clickMyaccount();
		logger.info("Clicked on my account");
		hp.clickRegister();
		logger.info("Clicked on registration");
		
		AccountRegistrationPage rp =new AccountRegistrationPage(driver);
		logger.info("providind all the details");
		rp.enterFirstName(RamdomeString());
		rp.enterLastName(RamdomeString());
		rp.enterEmail(RamdomeString()+"@gmail,com");
		rp.enterPhoneNO(RamdomNumber());
		String password = RamdomAlphaNumeric();
		rp.enterPassword(password);
		rp.enterConfirmPassword(password);
		rp.clickAgree();
		rp.clickContinue();
		}
		catch(Exception e)
		{
			logger.error("Test case faild");
			logger.debug("debug logs");
		}
	}

}
