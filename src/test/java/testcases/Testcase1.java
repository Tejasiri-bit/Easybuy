package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobject.Homepage;
import pageobject.Regpage;
import testbase.Registerpage;

public class Testcase1 extends Registerpage {
	
	
	@Test(groups= {"Regression","masters"})
	public void login()
	{
		
		logger.info("*****starting test ******");
		logger.debug("This debug log msg.....");
	Homepage hp =new Homepage(driver);
	hp.sigin();
	
	logger.info("****deatils filled ******");
	Regpage rp=new Regpage(driver);
	rp.username(p.getProperty("email"));
	rp.password(p.getProperty("password"));
	rp.button();
	   String  notsign = rp.notconform();
	  Assert.assertEquals(notsign, " Lost your password?");
	  
	}

}
