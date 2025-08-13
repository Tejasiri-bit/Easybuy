package testbase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class Registerpage {
	
	public WebDriver  driver;
	
	public Logger logger;
	public Properties p;
	
	@Parameters({"os","browser"})
	@BeforeClass
		public  void setup(String os,String br) throws IOException 
	{
		
		
		logger =LogManager.getLogger(this.getClass());
		
	switch(br.toLowerCase())
		{
	case "chrome" : driver=new ChromeDriver() ;break;
	case "edge"   :driver=new EdgeDriver(); break;
	case "firefox": driver=new FirefoxDriver();break;
	default: System.out.println("invalid browser");return;
		}
	
	FileReader file =new FileReader(".\\src\\test\\resources\\config.properties");
	p=new Properties();
	p.load(file);
	
	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(p.getProperty("appURL1"));
	}
		
		@AfterClass
		public void setout()
		{
			driver.quit();
		}
		
	}


