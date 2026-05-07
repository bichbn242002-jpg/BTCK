package feature;

import base.BaseTest;
import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.*;

import java.util.List;

public class CheckoutTest extends BaseTest {

    private void setupCheckout() {
        LoginPage lp = new LoginPage(driver);
        InventoryPage ip = new InventoryPage(driver);

        lp.open();
        lp.login("standard_user", "secret_sauce");

        ip.addTwoProducts();
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
    }

    @Test
    public void emptyForm() {
        setupCheckout();

        driver.findElement(By.id("continue")).click();

        Assert.assertTrue(driver.findElement(By.cssSelector(".error-message-container"))
                .getText().contains("First Name"));
    }

    @Test
    public void missingLastName() {
        setupCheckout();

        driver.findElement(By.id("first-name")).sendKeys("Bich");
        driver.findElement(By.id("continue")).click();

        Assert.assertTrue(driver.findElement(By.cssSelector(".error-message-container"))
                .getText().contains("Last Name"));
    }

    @Test
    public void verifyOverviewProducts() {
        setupCheckout();
        fillInfo();

        List<WebElement> items = driver.findElements(By.className("inventory_item_name"));

        Assert.assertEquals(items.size(), 2);
    }

    @Test
    public void verifyTotalCalculation() {
        setupCheckout();
        fillInfo();

        double item = Double.parseDouble(
                driver.findElement(By.className("summary_subtotal_label"))
                        .getText().replace("Item total: $", "")
        );

        double tax = Double.parseDouble(
                driver.findElement(By.className("summary_tax_label"))
                        .getText().replace("Tax: $", "")
        );

        double total = Double.parseDouble(
                driver.findElement(By.className("summary_total_label"))
                        .getText().replace("Total: $", "")
        );

        Assert.assertEquals(item + tax, total);
    }

    @Test
    public void finishOrder() {
        setupCheckout();
        fillInfo();

        driver.findElement(By.id("finish")).click();

        Assert.assertEquals(
                driver.findElement(By.className("complete-header")).getText(),
                "Checkout: Complete!"
        );
    }

    private void fillInfo() {
        driver.findElement(By.id("first-name")).sendKeys("Bich");
        driver.findElement(By.id("last-name")).sendKeys("Nguyen");
        driver.findElement(By.id("postal-code")).sendKeys("10000");
        driver.findElement(By.id("continue")).click();
    }
    @Test
    public void cancelFromOverviewBackToCart() {
        setupCheckout();
        fillInfo();

        driver.findElement(By.id("cancel")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
    }

    @Test
    public void cancelFromStepOneBackToCart() {
        setupCheckout();

        driver.findElement(By.id("cancel")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
    }

    @Test
    public void finishWithoutProducts() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();

        fillInfo();

        driver.findElement(By.id("finish")).click();

        // vẫn complete (system không check empty cart)
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete"));
    }

    @Test
    public void verifyTaxGreaterThanZero() {
        setupCheckout();
        fillInfo();

        double tax = Double.parseDouble(
                driver.findElement(By.className("summary_tax_label"))
                        .getText().replace("Tax: $", "")
        );

        Assert.assertTrue(tax > 0);
    }

    @Test
    public void refreshOverviewStillKeepData() {
        setupCheckout();
        fillInfo();

        driver.navigate().refresh();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
    }

    @Test
    public void backHomeAfterFinish() {
        setupCheckout();
        fillInfo();

        driver.findElement(By.id("finish")).click();
        driver.findElement(By.id("back-to-products")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }
}