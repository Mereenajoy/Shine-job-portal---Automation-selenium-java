package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import basepkg.BaseClass;

public class Dashboard extends BaseClass {
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="//*[@id=\"ReactContainer\"]/div[1]/header/nav/div/a/div")WebElement logo;
	@FindBy(tagName = "a")List<WebElement>li;
	@FindBy(xpath="	//*[@id=\"ReactContainer\"]/div[1]/header/nav/div/div/ul[2]/li[4]")
	WebElement profiledropdown;
	@FindBy(xpath="//*[@id=\"ReactContainer\"]/div[1]/header/nav/div/div/ul[2]/li[4]/ul/li[2]/a")
	WebElement myprofile;

	
	
	
	
	
	public Dashboard(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void profileDropdown() {
	    Actions act = new Actions(driver);
	    wait.until(ExpectedConditions.visibilityOf(profiledropdown)); // wait for dropdown to appear
	    act.moveToElement(profiledropdown).perform();
	}

	public void myProfile() {
	    wait.until(ExpectedConditions.elementToBeClickable(myprofile)); // wait until clickable
	    myprofile.click();
	}
	
	public String titleVerification() {
		return driver.getTitle();
	}
	
	public boolean logoverification() {
	    return logo.isDisplayed();
	}
	
	public int linksCount() {
	    return li.size();  // returns only the count
	}

	public List<WebElement> getAllLinks() {
	    return li;  // returns the list of WebElements
	}
}
