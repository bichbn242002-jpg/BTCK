package page;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class InventoryPage {

    WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    By addBtns = By.xpath("//button[contains(text(),'Add to cart')]");
    By badge = By.className("shopping_cart_badge");
    By sort = By.className("product_sort_container");

    public void addTwoProducts() {
        List<WebElement> list = driver.findElements(addBtns);
        list.get(0).click();
        list.get(1).click();
    }

    public String getBadge() {
        return driver.findElement(badge).getText();
    }

    public void sortBy(String text) {
        new Select(driver.findElement(sort)).selectByVisibleText(text);
    }
}