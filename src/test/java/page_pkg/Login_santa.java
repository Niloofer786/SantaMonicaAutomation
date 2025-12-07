package page_pkg;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_santa 
{
	ChromeDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//*[@id=\"UlMyAccount\"]") WebElement loginlink;
	@FindBy(xpath = "//*[@id=\"txtLogin\"]") WebElement uname;
	@FindBy(xpath = "//*[@id=\"txtPassword\"]") WebElement pwd;
	@FindBy(xpath = "//*[@id=\"btnlogin2\"]") WebElement loginbtn;
	@FindBy(xpath = "//*[@id=\"AlertPop\"]/div/div/div[3]/button") WebElement ok;
	
	public Login_santa(ChromeDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	
	public void loginclick()
	{
		wait.until(ExpectedConditions.elementToBeClickable(loginlink));
		loginlink.click();
	}
	public void setvalues(String username,String password) throws Exception
	{
		wait.until(ExpectedConditions.visibilityOf(uname));
        wait.until(ExpectedConditions.elementToBeClickable(uname));
        uname.clear();
        uname.sendKeys(username);

        wait.until(ExpectedConditions.visibilityOf(pwd));
        wait.until(ExpectedConditions.elementToBeClickable(pwd));
        pwd.clear();
        pwd.sendKeys(password);
			
	}
	
	public void loginbtnclick() throws Exception
	{
		wait.until(ExpectedConditions.elementToBeClickable(loginbtn));
		Thread.sleep(4000);
		loginbtn.click();
	}

	public void okclick() throws Exception
	{
		wait.until(ExpectedConditions.elementToBeClickable(ok));
		Thread.sleep(2000);
		ok.click();
	}
	public boolean isAlertDisplayed()
	{
		try
        {
	        wait.until(ExpectedConditions.visibilityOf(ok));
	        return true;
	    
        } catch (Exception e) 
		{
	        return false;
	    }
	}

}
