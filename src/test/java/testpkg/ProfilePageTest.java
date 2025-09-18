package testpkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.testng.annotations.Test;

import basepkg.BaseClass;

public class ProfilePageTest extends BaseClass {
	
	@Test(priority=8)
	public void profileSummaryTest() {
		test=extent.createTest("Profile Summary");

		personal.handlePopup();
		personal.profileSummary();
	}
	
	@Test(priority=9)
	public void fileUpload() throws Exception  {
		test=extent.createTest("Resume Upload");

		personal.handlePopup();  
		personal.resumeUpload();
		fileUpload("C:\\Users\\meree\\Downloads\\MereenaJoy__Resume.pdf");

		
	}
	public void fileUpload (String p) throws AWTException {
		
		StringSelection strselection = new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strselection, null);
		
		Robot robot = new Robot();
		robot.delay(3000);
		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.delay(9000);

	}
	
//	@Test
//	public void personalDetailsTest()
//	{
//		personal.handlePopup();
//
//		personal.personalScroll();
//		personal.setValues("Mereena JOY");
//		personal.setDob("24-12-1999");
//		personal.setGender();
//		personal.selectLanguages("English", "Malayalam" ,"Hindi");
//		personal.saveDetails();
//	}
	
//	@Test(priority=11)
//	public void setLogout() {
//		personal.LogoutDropdown();
//	}

}
