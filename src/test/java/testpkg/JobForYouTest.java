package testpkg;

import org.testng.annotations.Test;
import basepkg.BaseClass;

public class JobForYouTest extends BaseClass {

    @Test(priority = 1)
    public void testOpenJobsForYou() {
        test = extent.createTest("Job for You");

        // Open Jobs For You in new tab
        job.openJobsForYouInNewTab();

        // Switch focus to the new tab
        job.switchToJobsTab();

        // Verify title
        System.out.println("Jobs For You page title: " + driver.getTitle());
    }

    @Test(priority = 2)
    public void signOutTest() {
        test = extent.createTest("Log Out");

        // Perform logout
        job.setLogout();

        // Verify by printing
        System.out.println("Successfully logged out.");
    }
}

