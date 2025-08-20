// package pages;

// import java.util.List;

// import org.openqa.selenium.By;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.WebElement;

// public class PIMPage {
//     WebDriver driver;

//     By pimMenu = By.xpath("//span[text()='PIM']");
//     By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
//     By firstNameField = By.name("firstName");
//     By lastNameField = By.name("lastName");
//     By saveBtn = By.xpath("//button[@type='submit']");
//     By employeeListMenu = By.xpath("//a[text()='Employee List']");
//     By employeeTableRows = By.xpath("//div[@class='oxd-table-body']/div");

//     public PIMPage(WebDriver driver) {
//         this.driver = driver;
//     }

//     public void navigateToPIM() {
//         driver.findElement(pimMenu).click();
//     }

//     public void clickAddEmployee() {
//         driver.findElement(addEmployeeBtn).click();
//     }

//     public void addEmployee(String firstName, String lastName) {
//         driver.findElement(firstNameField).clear();
//         driver.findElement(firstNameField).sendKeys(firstName);
//         driver.findElement(lastNameField).clear();
//         driver.findElement(lastNameField).sendKeys(lastName);
//         driver.findElement(saveBtn).click();
//     }

//     public void openEmployeeList() {
//         driver.findElement(employeeListMenu).click();
//     }

//     public boolean searchEmployee(String fullName) {
//         List<WebElement> rows = driver.findElements(employeeTableRows);
//         for (WebElement row : rows) {
//             if (row.getText().contains(fullName)) {
//                 return true;
//             }
//         }
//         return false;
//     }
// }



package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PIMPage {
    WebDriver driver;

    By pimMenu = By.xpath("//span[text()='PIM']");
    By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
    By firstNameField = By.name("firstName");
    By lastNameField = By.name("lastName");
    By saveBtn = By.xpath("//button[@type='submit']");
    By employeeListMenu = By.xpath("//a[text()='Employee List']");

    // Search box & search button on Employee List
    By searchNameField = By.xpath("//label[text()='Employee Name']/../following-sibling::div//input");
    By searchBtn = By.xpath("//button[@type='submit']");
    By searchResult = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToPIM() {
        driver.findElement(pimMenu).click();
    }

    public void clickAddEmployee() {
        driver.findElement(addEmployeeBtn).click();
    }

    public void addEmployee(String firstName, String lastName) {
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(saveBtn).click();
    }

    public void openEmployeeList() {
        driver.findElement(employeeListMenu).click();
    }

    public boolean searchEmployeeByName(String fullName) {
        driver.findElement(searchNameField).clear();
        driver.findElement(searchNameField).sendKeys(fullName);
        driver.findElement(searchBtn).click();

        // wait briefly for results to refresh
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        WebElement row = driver.findElement(searchResult);
        return row.getText().contains(fullName);
    }
}
