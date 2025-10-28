package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage extends Basepage {
	
	public Homepage(WebDriver driver)
	  {
	 super(driver);
	  }
	  
	  By Myaccount=By.id("//span[normalize-space()='My Account']");
	  By Register=By.id("//span[normalize-space()='Register']");
	  By login=By.id("//span[normalize-space()='login']");
	  
	  
	  
	  public void myaccount()
	  {
	   driver.findElement(Myaccount).click();
	  }
	  public void clickRegister()
	  {
	    driver.findElement(Register).click();
	  }
	  public void clickLogin()
	  {
	    driver.findElement(login).click();

}
	  }