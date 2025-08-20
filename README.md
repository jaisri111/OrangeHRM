# OrangeHRM POM Automation (Login + PIM + Add/Verify Employees + Logout)

## How to run
1. Ensure you have Java 11+ and Maven installed.
2. In terminal:
   ```bash
   mvn clean test
   ```

This suite will:
- Login to OrangeHRM demo
- Hover and click PIM
- Add 4 employees
- Verify them in Employee List (prints "Name Verified")
- Logout

## Notes
- Uses WebDriverManager to auto-manage ChromeDriver.
- Update employee data in `tests/PIMWorkflowTest.java` if needed.
