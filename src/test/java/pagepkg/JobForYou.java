package pagepkg;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import basepkg.BaseClass;

public class JobForYou extends BaseClass {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//*[@id='webHeaderNova']/div/div/div[1]/ul/li[2]/a")
    WebElement jobDropdown;

    @FindBy(xpath = "//*[@id=\"webHeaderNova\"]/div/div/div[1]/ul/li[2]/div/ul/li/div/a/span[2]")
    WebElement job;

    @FindBy(xpath = "//*[@id=\"webHeaderNova\"]/div/div/div[3]/div[2]/a/span")
    WebElement logoutDropdown;

    @FindBy(xpath = "//*[@id=\"webHeaderNova\"]/div/div/div[3]/div[2]/div/div/a")
    WebElement signOut;

    // instead of caching WebElement → locate dynamically to avoid stale issue
    By jobsForYouLink = By.xpath("//a[@href='/myshine/lookingforyou']");

    public JobForYou(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ✅ Open link in new tab (safe, re-locates element fresh)
    public void openJobsForYouInNewTab() {
        WebElement jobsLink = wait.until(ExpectedConditions.elementToBeClickable(jobsForYouLink));
        String openInNewTab = Keys.chord(Keys.CONTROL, Keys.RETURN);
        jobsLink.sendKeys(openInNewTab);
    }

    // ✅ Switch to newly opened tab
    public void switchToJobsTab() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        if (tabs.size() > 1) {
            driver.switchTo().window(tabs.get(1)); // index 1 → new tab
        }
    }

    // ✅ Safe logout with wait
    public void setLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(signOut)).click();
    }
}
