package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DashboardPage {
    private WebDriver driver;

    private By pimMenu = By.xpath("//span[text()='PIM']");
    private By userDropdown = By.cssSelector("p.oxd-userdropdown-name");
    private By logoutBtn = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void hoverAndClickPIM() {
        WebElement pimElement = driver.findElement(pimMenu);
        new Actions(driver).moveToElement(pimElement).click().perform();
    }

    public void logout() {
        driver.findElement(userDropdown).click();
        driver.findElement(logoutBtn).click();
    }
}
