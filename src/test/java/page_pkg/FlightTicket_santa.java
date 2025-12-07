package page_pkg;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlightTicket_santa 
{
	ChromeDriver driver;
	
	@FindBy(xpath = "//*[@id=\"nav-flight-tab\"]") WebElement flight;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_rbRoundtrip\"]") WebElement radio;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_depCty_txt\"]") WebElement from;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_arrCty_txt\"]") WebElement to;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_depDt_txt\"]") WebElement deptDate;
	@FindBy(xpath = "//*[@id=\"ui-datepicker-div\"]/div[1]/table/tbody/tr[5]/td[3]/a") WebElement startdate;
	@FindBy(xpath = "//*[@id='showOneway']/div/div[2]/div/div[2]/div/span/span/i") WebElement returnDate;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_retDt_txt\"]") WebElement returndateselect;
	@FindBy(xpath = "//*[@id=\"ui-datepicker-div\"]/div[2]/table/tbody/tr[1]/td[6]/a")WebElement returndatesel;
	@FindBy(xpath = "//*[@id=\"showpaxcount\"]/div[1]/div[1]/div/div[1]/div") WebElement frstdropdown;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_Class\"]") WebElement flightclass;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_clsAdult\"]") WebElement traveller;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_clsChild\"]") WebElement child;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_clsInfants\"]") WebElement infant;
	@FindBy(xpath = "//*[@id=\"showpaxcount\"]/div[2]/div/span[2]") WebElement studentfare;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_btnsubmit\"]") WebElement submit;
	@FindBy(xpath = "//*[@id=\"ContentPlaceHolder1_ddl_Prefered_Airline\"]") WebElement airline;
	
	
	public FlightTicket_santa(ChromeDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void selectme()
	{
		flight.click();
		radio.click();
		
		
	}
	
	public void setvalues() throws Exception 
	{
		
		from.click();
		from.clear();
	    from.sendKeys("Cochin");
	    Thread.sleep(1000);
	    
	    Actions act=new Actions(driver);
	    act.sendKeys(Keys.ARROW_DOWN);
	    from.sendKeys(Keys.ENTER);
	    
	 
	    to.click();
	    to.clear();
	    to.sendKeys("Los Angeles");
	    Thread.sleep(1000);
	    act.sendKeys(Keys.ARROW_DOWN);
	    to.sendKeys(Keys.ENTER);
	 
	}
	
	public void clickDate()
	{
		deptDate.click();
		startdate.click();
		returnDate.click();
		returndateselect.click();
		returndatesel.click();
	}
	
	public void selectairline()
	{
		frstdropdown.click();
	   
		
		airline.sendKeys("KI-Adam Air");   

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='KI-Adam Air']")));

	    option.click();  
	    
	}
	
	public void selectclass()
	{
		flightclass.click();
		Select s=new Select(flightclass);
		s.selectByVisibleText("PremiumEconomy");
		
	}
	
	public void numbtraveller()
    {
		traveller.click();
		Select se=new Select(traveller);
		se.selectByValue("2");
		
	}
	
	public void numchild()
	{
		child.click();
		Select c=new Select(child);
		c.selectByValue("1");
		
	}
	
	public void numinfant()
	{
		infant.click();
		Select inf=new Select(infant);
		inf.selectByValue("1");
		studentfare.click();
		submit.click();
	
	}
	public void takescreenshotpls() throws Exception 
	{
		File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(screenshot,new File("C:\\Users\\Thoshiba\\Desktop\\selenium works\\projectscreenshot\\screen.png"));
		System.out.println("Screen shot saved succesfully");
		
	}
	
	public void newwindow() 
	{
	
		driver.get("https://santamonicaedu.in/test-centres/");
		
	}
	
	
}
