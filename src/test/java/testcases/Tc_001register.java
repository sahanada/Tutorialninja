package testcases;

import org.testng.annotations.Test;

import pageobject.Homepage;

public class Tc_001register extends Baseclass {
	
	@Test
	  public void verify_account_registration()
	  {
	    Homepage hp=new Homepage(driver);
	    hp.myaccount();
	    hp.clickRegister();
	  }
	  
	  
	    public void actualtest() throws InterruptedException {
	    logger.info("***** Starting TC_001register  ****"); 
	     Register rg = new Register(driver);
	     logger.info("***** Entering all the data  ****");
	     rg.firstname(randomeString().toUpperCase());
	     rg.lastname(randomeString().toUpperCase());
	     rg.Email(randomeString()+"@gmail.com");
	     rg.Telephone(randomeNumber());
	     String password = randomeAlphaNumeric();
	     rg.password(password);
	     rg.confirmpassword(password);
	     rg.Newsletter();
	     rg.checkbox();
	     rg.continuebutton();
	     logger.info("***** Closing TC_001register  ****");
	     Thread.sleep(5000);
	   }
	
	
}

