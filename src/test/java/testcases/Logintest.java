package testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import pageobject.Homepage;

public class Logintest {

	WebDriver driver;
	


	     @Test(groups= {"sanity","masters"})
         void Signup()
         {
        	 
        	 driver=new EdgeDriver();
       	 
        	 driver.get("https://easy-buy.in/");
        	 driver.manage().window().maximize();
         	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        	 
        	 Homepage hp=new Homepage(driver);
        	 hp.sigin();
        			 
         }	
	
}
