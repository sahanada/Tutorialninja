package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage extends Basepage {
	
	public Loginpage(WebDriver driver)
	  {
	 super(driver);
	  }
	  
	     
	       
	      By Email = By.xpath("//input[@id='input-email']");
	     
	      By password=By.xpath("//input[@id='input-password']");
	      By loginbutton =By.xpath("//input[@button='click-button-']");
	       
	  
	      public void Email(String em) {
	  driver.findElement(Email).sendKeys(em);
	  
	  
	}
	      
	   public void password(String pa) {
	  driver.findElement(password).sendKeys(pa);
	  
	  
	}
	    
	     public void loginbutton() {
	  driver.findElement(loginbutton).click();
	  

}
}
