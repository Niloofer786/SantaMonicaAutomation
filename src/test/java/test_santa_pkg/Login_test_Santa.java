package test_santa_pkg;

import org.testng.annotations.Test;
import basePackage.BaseClassSantamonica;
import page_pkg.Login_santa;
import utilities.ExcelUtils;

  public class Login_test_Santa extends BaseClassSantamonica
  {

  @Test
	
  public void datadrivern() throws Exception
  {
	  
	 
	    Login_santa obj=new Login_santa(driver);
	    String xl="C:\\Users\\Thoshiba\\Desktop\\selenium works\\santa_credentials.xlsx";
		
		String sheet="santa_credentials";
		int rowCount=ExcelUtils.getRowcount(xl,sheet);
		
		for(int i=0;i<=rowCount;i++)
		{
			String username=ExcelUtils.getCellValString(xl,sheet,i,0);
			System.out.println("User name: "+username);
			
			String password=ExcelUtils.getCellValString(xl,sheet,i,1);
			System.out.println("Password is :"+password);
			
			obj.loginclick();
			obj.setvalues(username, password);
			obj.loginbtnclick();
			
			if (obj.isAlertDisplayed()) 
			{
			    System.out.println("Invalid login – clicking OK");
			    obj.okclick();
			    
			} 
			else 
			{
			    System.out.println("Login successful – no alert.");
			  
			}
		
		}
		
  }
	
	

}
