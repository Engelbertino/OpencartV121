package testCases;



import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pagesObjects.HomePage;
import pagesObjects.LoginPage;
import pagesObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;





public class TC003_LoginDDT extends BaseClass{
	
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "Datadriven") // getting data provider from different class
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		
		logger.info("**** Starting TC003_LoginDDT*******");
		
		
		try 
		{
		// Home page 
		HomePage hp =new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
	
		// Login 
		LoginPage lp = new LoginPage(driver); 
		lp.setEmail(email);		
		lp.setPassword(pwd);		
		lp.clickLogin();
		
				
	
		// My Account 
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage =macc.isMyAccountPageExists();
		
		/*
		 * Data is valid - login success - test pass - logout
		 * Data is valid -- login failed -test fail 
		 * 
		 * Data is invalid - login success test logout 
		 * Data is invalid -- login failed - tes pass
		 */
		
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(true);
				
			}
			else
			{
				Assert.assertTrue(false);			
			}
			
		}
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(false);
				
			}
			else
			{
				Assert.assertTrue(true);		
			}
		}
	}
	catch (Exception e)
	{
		Assert.fail();
	}

		
	logger.info("**** Finished TC003_LoginDDT*******");
	}
	
}
