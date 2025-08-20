package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class EmployeeListPage {
    private WebDriver driver;

    // Table rows
    private By tableRows = By.cssSelector("div.oxd-table-body div.oxd-table-card");

    public EmployeeListPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean verifyEmployeeExists(String fullName) {
        // Scroll and search current loaded rows
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            if (row.getText().toLowerCase().contains(fullName.toLowerCase())) {
                System.out.println(fullName + " - Name Verified");
                return true;
            }
        }

        // Try to scroll to bottom to load more (if any)
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            if (row.getText().toLowerCase().contains(fullName.toLowerCase())) {
                System.out.println(fullName + " - Name Verified");
                return true;
            }
        }
        return false;
    }
}
