package pagepkg;



import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import basepkg.BaseClass;

public class loginPage extends BaseClass {
	
	WebDriver driver;
	WebDriverWait wait;
	
	
	@FindBy(xpath="//*[@id=\"__next\"]/header/div[3]/div/div/div[2]/div[1]/div/button")WebElement loginclk;
	@FindBy(id="id_email_login")WebElement email;
	@FindBy(xpath="//*[@id=\"id_password\"]")WebElement pwd;
	@FindBy(xpath="//*[@id=\"cndidate_login_widget\"]/div[1]/form[5]/ul[1]/li[4]/div/button")WebElement submit;
	@FindBy(xpath="//*[contains(@class,'btn-close')]")WebElement popupclose;

	public loginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		 
	}
	
	public void LoginClik() {
		loginclk.click();
	}
	
	public void setValues(String name , String pswd) {
		 
		email.clear();
		pwd.clear();
		email.sendKeys(name);
		pwd.sendKeys(pswd);
	
	}
	
	public void submitLogin() {
		submit.click();
	}
	
	public String loginvalidation() 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("/myshine/mydashboard"));
		return driver.getCurrentUrl();
	}
	
	public String titleVerification() {
		return driver.getTitle();
		
	}
	
	
	public void handlePopup() {
	    try {
	        // Wait briefly for popup
	        wait.withTimeout(Duration.ofSeconds(5))
	            .until(ExpectedConditions.visibilityOf(popupclose));
	        
	        if (popupclose.isDisplayed()) {
	            popupclose.click();
	            System.out.println("Popup closed successfully");
	        }
	    } catch (Exception e) {
	        System.out.println("No popup found at this moment");
	    }
	}
	
	

}
