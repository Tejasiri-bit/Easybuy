package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Regpage extends Basepage {

	public Regpage(WebDriver driver) {
		super(driver);
		
	}
	
	
	@FindBy(xpath="//input[@id='username']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement psd;
	
	@FindBy(xpath="//button[normalize-space()='Log in']")
	WebElement clck;
	
	@FindBy(xpath=" //a[normalize-space()='Lost your password']")
	WebElement notlogin;
	
	
	public void username (String emailid)
	{
		email.sendKeys(emailid);
	}

	public void password (String pwd)
	{
		psd.sendKeys(pwd);
	}
	
	public void button() {
		clck.click();
	}
	
	public String notconform()
	{
		return notlogin.getText();
	}
	
	
}
