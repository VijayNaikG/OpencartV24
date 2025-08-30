package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass

{
	@Test (dataProvider="LoginData",dataProviderClass= DataProviders.class ,groups = "DataDriven")
	public void verify_LoginDDT(String email,String pwd,String exp)
	{
		logger.info("starting the DDT on login");
		
		        
		        
		        //home page
				HomePage hp = new HomePage(driver);
				hp.clickMyaccount();
				hp.clickOnLogin();
				
				
				//login page
				LoginPage lp = new LoginPage(driver);
			
				lp.EnterEmail(email);
				lp.EnterPasswoed(pwd);
				lp.ClickLogin();
				
				try
				{
				//myaccount page
				MyAccountPage ap = new MyAccountPage(driver);
				boolean tragetPage = ap.VerifyMyAccount();
				
				if(exp.equalsIgnoreCase("valid"))
				{
					if(tragetPage)
					{
					ap.ClickLogout();
					Assert.assertTrue(true);
				    }
				    else
				    {
					   Assert.fail("expected vaild login but login faild");
				    }
				}
				
				if(exp.equalsIgnoreCase("invalid"))
				{
					if(tragetPage)
					{
					ap.ClickLogout();
					Assert.fail("expected invaild login but login is secceeded");
				    }
				    else
				    {
					   Assert.assertTrue(true);
				    }
				}
				}
				catch(Exception e)
				{
					Assert.fail();
				}
			
				
				logger.info("Finshing the DDT on login");
	}

}
