package page;

import org.openqa.selenium.*;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCheckout() {
        driver.findElement(By.id("checkout")).click();
    }

    public void fillInfo(String f, String l, String zip) {
        driver.findElement(By.id("first-name")).sendKeys(f);
        driver.findElement(By.id("last-name")).sendKeys(l);
        driver.findElement(By.id("postal-code")).sendKeys(zip);
        driver.findElement(By.id("continue")).click();
    }

    public void finish() {
        driver.findElement(By.id("finish")).click();
    }

    public String getTitle() {
        return driver.findElement(By.className("complete-header")).getText();
    }
}