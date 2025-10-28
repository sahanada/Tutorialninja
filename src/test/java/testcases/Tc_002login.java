package testcases;

import org.testng.annotations.Test;

import pageobject.Homepage;
import pageobject.Loginpage;

public class Tc_002login extends Baseclass {
	
	@Test

	  public void checkin() throws InterruptedException 
	  {
	    
	    
	    Homepage hp=new Homepage(driver);
	    hp.myaccount();
	    hp.clickLogin();

	     Loginpage lg= new Loginpage(driver);
	     lg.Email("Ammulu@gmail.com");
	     lg.password("Ammulu@123");
	     lg.loginbutton();
	     }


}
