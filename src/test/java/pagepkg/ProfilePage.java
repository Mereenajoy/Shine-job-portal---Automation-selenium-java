package pagepkg;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import basepkg.BaseClass;

public class ProfilePage extends BaseClass {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="//*[@id=\"__next\"]/div[4]/div/div/div[2]/div[1]/div/div[1]/button")WebElement summaryIcon;
	@FindBy(xpath="//*[@id=\"__next\"]/div[4]/div/div/div[2]/div[1]/div[2]/div/div[2]/textarea")WebElement textarea;
	@FindBy(xpath="//*[@id=\"__next\"]/div[4]/div/div/div[2]/div[1]/div[2]/div/div[3]/button") WebElement saveBtn;

	@FindBy(xpath="//*[@id=\"__next\"]/div[4]/div/div/div[2]/div[2]/div[1]/button")WebElement resumeUploadIcon;
	
	@FindBy(xpath="//*[contains(@class,'btn-close')]")WebElement popupclose;
	
//	
//	@FindBy(xpath="//*[@id=\"__next\"]/div[4]/div/div/div[2]/div[11]/div[1]/button")WebElement personalIcon;
//	@FindBy(xpath="//*[@id=\"__next\"]/div[4]/div/div/div[2]/div[11]/div[3]/div/div[2]/div[1]/div[1]/input")
//	WebElement fullName;
//	@FindBy(xpath="//*[@id=\"__next\"]/div[4]/div/div/div[2]/div[11]/div[3]/div/div[2]/div[1]/div[2]/input")
//	WebElement dateOfBirth;
//	@FindBy(xpath="//*[@id=\"__next\"]/div[4]/div/div/div[2]/div[11]/div[3]/div/div[2]/div[2]/div/div/label[2]/input")
//	WebElement FemaleRadio;
//	@FindBy(xpath="//input[@placeholder='Enter & Select Language']")
//	WebElement languageInput;
//
//	@FindBy(xpath="//button[contains(@class,'personalDetails_saveBtn')] | //button[text()='Save']")
//	WebElement saveIcon;

	
	
	public ProfilePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void profileSummary() {
		summaryIcon.click();
		textarea.clear();
		textarea.sendKeys("As a recent MCA graduate from Marian College Kuttikkanam, I’m currently focused on building a career in software testing and quality assurance. ");
		saveBtn.click();
		
	}
	
	public void resumeUpload() {
		resumeUploadIcon.click();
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
//	
//	public void personalScroll() {
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//	    js.executeScript("arguments[0].scrollIntoView(true);", personalIcon);
//	    js.executeScript("arguments[0].click();", personalIcon);  // force click
//	}
//	
//	public void setValues(String fname) {
//		fullName.clear();
//		fullName.sendKeys(fname);
//	}
//	
//	public void setDob(String dob) {
//		 wait.until(ExpectedConditions.elementToBeClickable(dateOfBirth));
//		    dateOfBirth.sendKeys(Keys.chord(Keys.CONTROL, "a")); // select all
//		    dateOfBirth.sendKeys(Keys.DELETE);                   // clear properly
//		    dateOfBirth.sendKeys(dob);                 
//	}
//	
//	public void setGender() {
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//	    js.executeScript("arguments[0].click();", FemaleRadio);
//	}
//	
//	
//	public void selectLanguages(String... languages) {
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    for (String lang : languages) {
//	        languageInput.sendKeys(lang);
//	        WebElement suggestion = wait.until(ExpectedConditions
//	            .visibilityOfElementLocated(By.xpath("//div[contains(text(),'" + lang + "')]")));
//	        suggestion.click();
//	    }
//	}
//
//	public void saveDetails() {
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    wait.until(ExpectedConditions.elementToBeClickable(saveIcon)).click();
//	}
//	
	

	
	
	
	
	
	
	
	
}
