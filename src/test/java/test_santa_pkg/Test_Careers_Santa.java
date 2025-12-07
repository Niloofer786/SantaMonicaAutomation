package test_santa_pkg;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import basePackage.BaseClassSantamonica;
import page_pkg.Careers;

public class Test_Careers_Santa extends BaseClassSantamonica
{
	
	Careers object;
	
	@BeforeClass
	public void init() 
	{
		object=new Careers(driver);
		
	}
	
	
	@Test (dependsOnMethods = {"bookFlight"})
	
	public void fileup() throws Exception
	{
		
		object.mouseoverme();
		object.clickabout();
		object.clickcareers();
		object.applynow();
	}
	

}
