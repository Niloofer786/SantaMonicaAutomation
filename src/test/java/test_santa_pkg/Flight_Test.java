package test_santa_pkg;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import basePackage.BaseClassSantamonica;
import page_pkg.FlightTicket_santa;

public class Flight_Test extends BaseClassSantamonica
{
	 FlightTicket_santa ob;
	
	 @BeforeClass
	 public void initPage() 
	 
	 {
	        ob = new FlightTicket_santa(driver);  
	 }
	
	 @Test(dependsOnMethods = "datadrivern",priority = 1)
	
	public void bookFlight() throws Exception
	{
		
		ob.selectme();
		ob.setvalues();
		ob.clickDate();
		ob.selectairline();
		ob.selectclass();
		ob.numbtraveller();
		ob.numchild();
		ob.numinfant();
		Thread.sleep(4000);
		ob.takescreenshotpls();
		
		
	}
	
	@Test(dependsOnMethods = "bookFlight", priority = 2)
	public void opennewwindow() throws Exception
	{
		
		
		ob.newwindow();
		
	}


}
