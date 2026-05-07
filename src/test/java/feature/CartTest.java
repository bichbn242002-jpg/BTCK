package feature;

import base.BaseTest;
import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.*;

import java.util.List;

public class CartTest extends BaseTest {

    private void setupCart() {
        LoginPage lp = new LoginPage(driver);
        InventoryPage ip = new InventoryPage(driver);

        lp.open();
        lp.login("standard_user", "secret_sauce");

        ip.addTwoProducts();
        driver.findElement(By.className("shopping_cart_link")).click();
    }

    @Test
    public void verifyItemCount() {
        setupCart();
        Assert.assertEquals(driver.findElements(By.className("inventory_item_name")).size(), 2);
    }

    @Test
    public void removeOneProduct() {
        setupCart();

        driver.findElements(By.xpath("//button[contains(text(),'Remove')]")).get(0).click();

        Assert.assertEquals(driver.findElements(By.className("inventory_item_name")).size(), 1);
    }

    @Test
    public void removeAllProducts() {
        setupCart();

        List<WebElement> remove = driver.findElements(By.xpath("//button[contains(text(),'Remove')]"));
        for (WebElement r : remove) r.click();

        Assert.assertEquals(driver.findElements(By.className("inventory_item_name")).size(), 0);
    }

    @Test
    public void continueShopping() {
        setupCart();

        driver.findElement(By.id("continue-shopping")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void checkoutNavigation() {
        setupCart();

        driver.findElement(By.id("checkout")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }
    @Test
    public void cartItemPersistAfterRefresh() {
        setupCart();

        driver.navigate().refresh();

        Assert.assertEquals(driver.findElements(By.className("inventory_item_name")).size(), 2);
    }

    @Test
    public void removeAndBackToInventory() {
        setupCart();

        driver.findElements(By.xpath("//button[contains(text(),'Remove')]")).get(0).click();
        driver.findElement(By.id("continue-shopping")).click();

        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, "1");
    }

    @Test
    public void openCartWithoutProduct() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        driver.findElement(By.className("shopping_cart_link")).click();

        Assert.assertEquals(driver.findElements(By.className("inventory_item_name")).size(), 0);
    }

    @Test
    public void verifyCartUrl() {
        setupCart();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));
    }
}