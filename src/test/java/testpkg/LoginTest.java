package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import utilities.ExcelUtils;

public class LoginTest extends BaseClass{
	
//	@Test(priority=1)
//	public void ShineLogin() {
//		login.LoginClik();
//		
//	}
	
	@Test(priority=1)
	public void login() throws Exception {
		test=extent.createTest("Login");
		login.LoginClik();
		login.handlePopup();
//		login.setValues("mereenajoy26@gmail.com", "2025@Mereenajoy");
	     String xl = "C:\\Users\\meree\\OneDrive\\Desktop\\shine.xlsx";
	        String Sheet = "Sheet1";
	        int rowCount = ExcelUtils.getRowCount(xl, Sheet);

	        for (int i = 1; i <= rowCount; i++) {
	            String UserName = ExcelUtils.getCellvalues(xl, Sheet, i, 0);
	            String Pwd = ExcelUtils.getCellvalues(xl, Sheet, i, 1);

	            System.out.println("username----" + UserName);
	            System.out.println("password-------" + Pwd);

	            login.setValues(UserName, Pwd);
	            login.submitLogin();
	            Thread.sleep(2000); // wait for login to complete

//	            String currentUrl = driver.getCurrentUrl();
//	            System.out.println("Current URL: " + currentUrl);
//
//	            if (currentUrl.contains("inventory.html")) {
//	                System.out.println("Login successful for: " + UserName);
//	                break; 
//	            } else {
//	                System.out.println(" Login failed for: " + UserName);
//
//	                driver.get("https://www.shine.com/");
//	                
//	                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
//
//	                login = new loginPage(driver);
        }
	}
	
//	@Test(priority=3)
//	public void SubmitButn() {
//		login.submitLogin();
//	}
	
	@Test(priority=2)
	public void LoginVal() {
		test=extent.createTest("Login validation");

		String actual= login.loginvalidation(); 
		Assert.assertEquals(actual, "https://www.shine.com/myshine/mydashboard/");
		System.out.println("-----------login successfull---------------"); 
	}
}
