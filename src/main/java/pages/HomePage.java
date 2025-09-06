package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    private By signupLink = By.id("signin2");
    private By loginLink = By.id("login2");
    private By cartLink = By.id("cartur");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSignup() {
        driver.findElement(signupLink).click();
    }

    public void clickLogin() {
        driver.findElement(loginLink).click();
    }

    public void selectCategory(String category) {
        driver.findElement(By.linkText(category)).click();
    }

    public void goToCart() {
        driver.findElement(cartLink).click();
    }
}
