package basePackage;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseClassSantamonica 
{
    public static ChromeDriver driver;
	
    @BeforeSuite
	public void setup()
	{
    	if (driver == null) 
    	{
		   driver=new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.get("https://www.santamonicafly.com/Home.aspx");
    	}
	}
   
    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
}
