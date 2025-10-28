package testcases;

import org.testng.annotations.Test;

import pageobject.Homepage;
import pageobject.Loginpage;
import utilities.Dataprovider;

public class Tc_003_LoginDDt extends Baseclass {
	
	@Test(dataProvider="LoginData",dataProviderClass=Dataprovider.class)
	 public void verify_loginDDT(String email, String password, String exp)
	 {
	  //Home page
	   Homepage hp=new Homepage(driver);
	   hp.myaccount();
	   hp.clickLogin(); //Login link under MyAccount
	    
	   //Login page
	   Loginpage lg=new Loginpage(driver);
	   lg.Email(email);
	   lg.password(password);
	   lg.loginbutton(); //Login button
	   
	 
	   
	  }

}
