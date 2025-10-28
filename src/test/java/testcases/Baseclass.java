package testcases;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.beust.jcommander.Parameters;

public class Baseclass {
	
	public WebDriver driver;
	  
	@BeforeClass
	@Parameters({"os", "browser"})


	  public void oppenapp(String os,String br) throws InterruptedException {
	  switch(br.toLowerCase())
	    {
	    case "chrome": driver=new ChromeDriver(); break;
	    case "edge": driver=new EdgeDriver(); break;
	    case "firefox": driver=new FirefoxDriver(); break;
	    default: System.out.println("No matching browser..");
	       return;
	    }
	   driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
	     driver.manage().window().maximize();
	     Thread.sleep(5000);   
	  }
	  @AfterClass
	   public void tearDown() {
	    driver.quit();
	  }
	  public String randomString()
	   {
	    String generatedString=RandomStringUtils.randomAlphabetic(5);
	    return generatedString;
	   }
	   
	   public String randomNumber()
	   {
	    String generatedString=RandomStringUtils.randomNumeric(10);
	    return generatedString;
	   }
	   
	   public String randomAlphaNumeric()
	   {
	    String str=RandomStringUtils.randomAlphabetic(3);
	    String num=RandomStringUtils.randomNumeric(3);
	    
	    return (str+"@"+num);
	   
	   
	   }
}
