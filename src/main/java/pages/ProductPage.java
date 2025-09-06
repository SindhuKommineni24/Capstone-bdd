package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    private By firstProduct = By.cssSelector(".card-title a");
    private By addToCartButton = By.cssSelector(".btn-success");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }

    public void clickAddToCart() {
        driver.findElement(addToCartButton).click();
    }
}

