package testpkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;

public class DashboardTest extends BaseClass{
	
	  @Test(priority=4)
	  public void profileTest() {
			test=extent.createTest("Profile dropDown");

	      dash.profileDropdown();   // hovers over dropdown
	      dash.myProfile();   // clicks profile

	  }
	  
	
	@Test(priority=5)
	public void titleverification()
	
	{	
		test=extent.createTest("Title Verification");

		String actualtitle=dash.titleVerification();
		String expectedtitle="Shine.com";
		System.out.println("Title: "+actualtitle);
		if (actualtitle.equals(expectedtitle))
		{
			System.out.println("--------------Title is as expected------------");
		}
		else
		{
			System.out.println("-------------Title is not as expected------------");
		}
	}
	
	  @Test(priority=3)
	    public void logoVerificationTest() {
			test=extent.createTest("Logo Verification");

	        Assert.assertTrue(dash.logoverification(), "Logo is not displayed!");
	    }
	  
	  @Test(priority=6)
	  public void linkscount() {
			test=extent.createTest("Link Count");

	      int linkcount = dash.linksCount();
	      System.out.println("linkcount= " + linkcount);
	  }

	  @Test(priority=7)
	  public void linkverification() throws MalformedURLException, URISyntaxException, IOException {
			test=extent.createTest("Link Verification");

	      for(WebElement e : dash.getAllLinks()) {   // from Dashboard page
	          String links = e.getAttribute("href");
	          String linktext = e.getText();
	          verify(links, linktext);   // ✅ call your custom verify method
	      }
	  }

	  public void verify(String link, String linktext) throws URISyntaxException, MalformedURLException, IOException {
	      try {
	          URI ob = new URI(link);
	          HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();
	          
	          if (con.getResponseCode() >= 400) {
	              System.out.println(linktext + " --- " + link + " --- Broken link, response code: " + con.getResponseCode());
	          } else if (con.getResponseCode() == 200) {
	              System.out.println(linktext + " --- " + link + " --- Successful link, response code: 200");
	          } else {
	              System.out.println(linktext + " --- " + link + " --- Other response code: " + con.getResponseCode());
	          }
	      } catch (Exception e) {
	          System.out.println(e.getMessage());
	      }
	  }
	  
	  
	  
	


}
