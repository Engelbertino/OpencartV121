package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pagesObjects.AccountRegistrationPage;
import pagesObjects.HomePage;
import testBase.BaseClass; 

public class TC001_AccountRegristrationTest extends BaseClass
{
	
	@Test(groups = {"Regression", "Master"})
	public void verify_account_registration_() throws InterruptedException
	{
		logger.info("****** Strarting TC001_AccountRegistrationTest ******");
		
		
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		logger.info("Clicked on MyAccount link ");
		
		hp.clickRegister();
		logger.info("Clicked on Register Link ");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		
		logger.info("Providing custstomer details... ");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");
		regpage.setTelephone(randomeNumber());
		
		String password = randomAlphaNumeric();
		regpage.setPassword(password);
		Thread.sleep(1000);
		regpage.setConfirmPassword(password);
			
		
	/*	
	 * regpage.setFirstName("John");
		regpage.setLastName("David");
		regpage.setEmail("cjohndavidf@gmail.com"); // randomly generated the email (abc, b, x, a,c)
		regpage.setTelephone("23123123");
		
		//String password = randomAlphaNumeric();
		regpage.setPassword("xyz123456");
		Thread.sleep(2000);
		regpage.setConfirmPassword("xyz123456");
	*/
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		
		logger.info("Validating expected message...");
		String confmsg = regpage.getConfirmationMsg();
		if(confmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else 
		{
			logger.error("Test failed...");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(confmsg, "our Account Has Been Created!");
		}
		catch (Exception e) 
		{
			Assert.fail();
		}
		
		logger.info("****** Finish TC001_AccountRegistrationTest ******");
	}
	
		
	
}
