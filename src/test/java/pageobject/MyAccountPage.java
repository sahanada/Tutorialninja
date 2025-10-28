package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccountPage extends Basepage {
	
	public MyAccountPage(WebDriver driver) {
		  super(driver);
		}
		By myaccount=By.xpath("//h2[normalize-space()='My Account']");


}
