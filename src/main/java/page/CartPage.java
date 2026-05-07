package page;

import org.openqa.selenium.*;

import java.util.List;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartLink = By.className("shopping_cart_link");
    By items = By.className("inventory_item_name");
    By removeBtns = By.xpath("//button[contains(text(),'Remove')]");

    public void openCart() {
        driver.findElement(cartLink).click();
    }

    public int getItemCount() {
        return driver.findElements(items).size();
    }

    public int getRemoveCount() {
        return driver.findElements(removeBtns).size();
    }
}