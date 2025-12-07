package page_pkg;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Careers 
{
	ChromeDriver driver;
	
	@FindBy(xpath = "//*[@id=\"menu-item-567\"]/a") WebElement studyabroad;
	@FindBy(xpath = "//*[@id=\"menu-item-1128\"]/a") WebElement findcourse;
	@FindBy(xpath = "//*[@id=\"menu-item-53\"]/a") WebElement aboutus;
	@FindBy(xpath = "//*[@id=\"menu-item-54\"]/a") WebElement testprep;
	@FindBy(xpath = "//*[@id=\"menu-item-57\"]/a") WebElement services;
	@FindBy(xpath = "//*[@id=\"menu-item-1795\"]/a") WebElement careers;
	@FindBy(xpath = "/html/body/div[1]/div[3]/div/div[2]/div[3]/div/div/a[2]") WebElement apply;
	@FindBy(xpath = "//*[@id=\"wpcf7-f419-o1\"]/form/div[2]/span/input")WebElement unamefile;
	@FindBy(xpath = "//*[@id=\"wpcf7-f419-o1\"]/form/div[3]/span/input")WebElement emailfile;
	@FindBy(name="userfile")WebElement choosefile;
	@FindBy(xpath = "//*[@id=\"wpcf7-f419-o1\"]/form/div[6]/input")WebElement applybtn;
	
	
	public Careers(ChromeDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void mouseoverme() throws Exception
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(studyabroad));
	    
	    Actions act=new Actions(driver);
		act.moveToElement(studyabroad).perform();
		act.moveToElement(findcourse).perform();
		act.moveToElement(aboutus).perform();
		act.moveToElement(testprep).perform();
		act.moveToElement(services).perform();
		
	}
	
	public void clickabout()
	{
		aboutus.click();
	}
	
	public void clickcareers()
	{
		careers.click();
	}
	
	public void applynow() throws Exception
	{
		Actions ac=new Actions(driver);
		apply.click();
		ac.scrollByAmount(0, 200).perform();
		unamefile.sendKeys("Sameer");
		emailfile.sendKeys("Sameer@gmail.com");
		choosefile.sendKeys("C:\\Users\\Thoshiba\\Desktop\\selenium works\\screenshot\\fblogin.jpg");
		Thread.sleep(2000);
		System.out.println("File Selected");
		applybtn.click();
		System.out.println("Automation project : "+driver.getTitle());
	
	}
	
	

}
