package basepkg;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.Dashboard;
import pagepkg.JobForYou;
import pagepkg.ProfilePage;
import pagepkg.loginPage;

public class BaseClass {
	public static WebDriver driver;
	public static loginPage login;
	public static Dashboard dash;
	public static ProfilePage personal;
	public static JobForYou job;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
		
	
	
	@BeforeTest
	public void setup() {
		
		reporter=new ExtentSparkReporter("./Reports/myreport.html");
		reporter.config().setDocumentTitle("AutomationReport");
		reporter.config().setReportName("Functional test");
		reporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "window 10");
		extent.setSystemInfo("testername", "mereena");
		extent.setSystemInfo("Browser name", "chrome");
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies(); 

		driver.manage().window().maximize();
		driver.get("https://www.shine.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		

		
	}
	
	@BeforeMethod
	public void method() {
		login=new loginPage(driver);
		dash = new Dashboard(driver);
		personal= new ProfilePage(driver);
		job = new JobForYou(driver);
	

		
	}
	
	@AfterTest
	public void tearDown() {
		extent.flush();

		driver.close();	}
	
	@AfterMethod
	public void browserclose(ITestResult result) throws IOException {
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, "test case failed is" +result.getName());
			test.log(Status.FAIL, "test case failed is" +result.getThrowable());

		}
		
		else if(result.getStatus()==ITestResult.SKIP) {
			test.log(Status.SKIP, "test case skippd is" +result.getName());
		}
		
		else if(result.getStatus()==ITestResult.SUCCESS){
			test.log(Status.PASS, "test case is passed" +result.getName());
		
		}
		
	}

}
