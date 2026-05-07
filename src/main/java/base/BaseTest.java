package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseTest {

    protected static WebDriver driver;

    @BeforeSuite
    public void setupSuite() {
        System.out.println("=== OPEN BROWSER 1 LẦN ===");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterSuite
    public void tearDownSuite() {
        System.out.println("=== CLOSE BROWSER SAU KHI CHẠY XONG ===");
        if (driver != null) {
            driver.quit();
        }
    }
}