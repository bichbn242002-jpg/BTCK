package feature;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.*;

import java.util.List;

public class InventoryTest extends BaseTest {

    @Test
    public void addTwoProducts() {
        LoginPage lp = new LoginPage(driver);
        InventoryPage ip = new InventoryPage(driver);

        lp.open();
        lp.login("standard_user", "secret_sauce");

        ip.addTwoProducts();

        Assert.assertEquals(ip.getBadge(), "2");
    }

    @Test
    public void addRemoveAddAgain() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        WebElement btn = driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]")).get(0);

        btn.click();
        driver.findElement(By.xpath("//button[contains(text(),'Remove')]")).click();
        btn = driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]")).get(0);
        btn.click();

        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, "1");
    }

    @Test
    public void addAllProducts() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        List<WebElement> btns = driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]"));

        for (WebElement b : btns) b.click();

        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, String.valueOf(btns.size()));
    }

    @Test
    public void sortPriceLowHighFull() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        new Select(driver.findElement(By.className("product_sort_container")))
                .selectByVisibleText("Price (low to high)");

        List<WebElement> prices = driver.findElements(By.className("inventory_item_price"));

        for (int i = 0; i < prices.size() - 1; i++) {
            double p1 = Double.parseDouble(prices.get(i).getText().replace("$", ""));
            double p2 = Double.parseDouble(prices.get(i + 1).getText().replace("$", ""));
            Assert.assertTrue(p1 <= p2);
        }
    }

    @Test
    public void productNameNotEmpty() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        List<WebElement> items = driver.findElements(By.className("inventory_item_name"));

        for (WebElement i : items) {
            Assert.assertFalse(i.getText().trim().isEmpty());
        }
    }
    @Test
    public void addSameProductMultipleTimes() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        WebElement btn = driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]")).get(0);
        btn.click();

        // click lại (không được add thêm)
        driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]")).get(0);

        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, "1");
    }

    @Test
    public void verifyInventoryCountStableAfterSort() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        int before = driver.findElements(By.className("inventory_item")).size();

        new Select(driver.findElement(By.className("product_sort_container")))
                .selectByVisibleText("Name (Z to A)");

        int after = driver.findElements(By.className("inventory_item")).size();

        Assert.assertEquals(before, after);
    }

    @Test
    public void verifyAllImagesLoaded() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        List<WebElement> imgs = driver.findElements(By.tagName("img"));

        for (WebElement img : imgs) {
            String src = img.getAttribute("src");
            Assert.assertNotNull(src);
        }
    }

    @Test
    public void addThenNavigateBackStillKeepCart() {
        LoginPage lp = new LoginPage(driver);
        lp.open();
        lp.login("standard_user", "secret_sauce");

        driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]")).get(0).click();

        driver.navigate().refresh();

        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, "1");
    }
}