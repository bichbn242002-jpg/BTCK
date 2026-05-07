package feature;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginSuccess() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        lp.login("standard_user", "secret_sauce");

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void loginWrongPassword() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        lp.login("standard_user", "wrong");

        String error = driver.findElement(By.cssSelector(".error-message-container")).getText();
        Assert.assertTrue(error.contains("Username and password do not match"));
    }

    @Test
    public void loginLockedUser() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        lp.login("locked_out_user", "secret_sauce");

        String error = driver.findElement(By.cssSelector(".error-message-container")).getText();
          Assert.assertTrue(error.contains("locked out"));
    }

    @Test
    public void loginEmpty() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        driver.findElement(By.id("login-button")).click();

        String error = driver.findElement(By.cssSelector(".error-message-container")).getText();
        Assert.assertTrue(error.contains("Username is required"));
    }

    @Test
    public void loginOnlyUsername() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("login-button")).click();

        String error = driver.findElement(By.cssSelector(".error-message-container")).getText();
        Assert.assertTrue(error.contains("Password is required"));
    }

    @Test
    public void loginOnlyPassword() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String error = driver.findElement(By.cssSelector(".error-message-container")).getText();
        Assert.assertTrue(error.contains("Username is required"));
    }
    @Test
    public void loginCaseInsensitiveUsername() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        lp.login("STANDARD_USER", "secret_sauce");

        // system này thường phân biệt hoa/thường → expect fail
        String error = driver.findElement(By.cssSelector(".error-message-container")).getText();
        Assert.assertTrue(error.length() > 0);
    }

    @Test
    public void loginTrimWhitespace() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        lp.login(" standard_user ", " secret_sauce ");

        // tùy system, nếu không trim thì fail
        Assert.assertTrue(driver.findElement(By.cssSelector(".error-message-container")).isDisplayed());
    }

    @Test
    public void loginMultipleAttempts() {
        LoginPage lp = new LoginPage(driver);

        lp.open();
        for (int i = 0; i < 3; i++) {
            lp.login("standard_user", "wrong");
        }

        String error = driver.findElement(By.cssSelector(".error-message-container")).getText();
        Assert.assertTrue(error.contains("Username and password do not match"));
    }
}