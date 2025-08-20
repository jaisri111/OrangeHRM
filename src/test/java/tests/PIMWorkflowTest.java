package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.PIMPage;

public class PIMWorkflowTest {
    WebDriver driver;
    LoginPage loginPage;
    PIMPage pimPage;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage = new LoginPage(driver);
        pimPage = new PIMPage(driver);

        // Login
        loginPage.login("Admin", "admin123");
    }

    @Test
    public void testPIMWorkflow_AddAndVerifyAndLogout() throws InterruptedException {
        pimPage.navigateToPIM();

        // Employees to add
        String[][] employees = {
                {"John", "Smith"},
                {"Alice", "Brown"},
                {"Michael", "Johnson"}
        };

        // Add employees
        for (String[] emp : employees) {
            pimPage.clickAddEmployee();
            pimPage.addEmployee(emp[0], emp[1]);
            Thread.sleep(2000); // wait for save
            pimPage.navigateToPIM();
        }

        // Verify employees
        pimPage.openEmployeeList();
        for (String[] emp : employees) {
            String fullName = emp[0] + " " + emp[1];
            // boolean found = pimPage.searchEmployee(fullName);
            boolean found = pimPage.searchEmployeeByName(fullName);

            Assert.assertTrue(found, "Employee not found in list: " + fullName);
            if (found) {
                System.out.println("Name Verified: " + fullName);
            }
        }

        // Logout
        loginPage.logout();
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
