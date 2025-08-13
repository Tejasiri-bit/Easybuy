package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends Basepage {

	public Homepage(WebDriver driver) {
		
		super(driver);
		
		
	}
	
	
	@FindBy(xpath= "//div[@class='primary-text']")
	WebElement clk;
	
	public void sigin()
	{
		clk.click(); 
	}
}
	
	
	
	
	/*@FindBy(xpath="//input[@placeholder='Username']")
	WebElement un;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement pd;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement lg;
	
	
	public void username(String email)
	{
		un.sendKeys(email);
	}
	
       public void password(String pws)
       {
    	   pd.sendKeys(pws);
}
 public void button ()
 {
	 lg.click();
 }     */
	   


