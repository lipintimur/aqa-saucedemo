package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {

    private WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    private By inventoryList = By.className("inventory_list");

    public boolean isOpened() {
        return driver.findElement(inventoryList).isDisplayed();
    }
}
