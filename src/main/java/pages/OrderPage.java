package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage {

    WebDriver driver;

    // Locators
    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By cardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");
    private By purchaseButton = By.xpath("//button[text()='Purchase']");
    private By confirmationMessage = By.xpath("//h2[text()='Thank you for your purchase!']");
    private By okButton = By.xpath("//button[text()='OK']");

    // Constructor
    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Fill Order Details (With City Field)
    public void fillOrderDetails(String name, String country, String city) throws InterruptedException {
        Thread.sleep(1000); // wait for modal to load
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(countryField).sendKeys(country);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(cardField).sendKeys("1234567890123456");
        driver.findElement(monthField).sendKeys("09");
        driver.findElement(yearField).sendKeys("2025");
    }

    // Click Purchase
    public void clickPurchase() throws InterruptedException {
        Thread.sleep(2000); // wait before clicking
        driver.findElement(purchaseButton).click();
    }

    // Verify Order Confirmation
    public boolean isOrderConfirmed() {
        return driver.findElement(confirmationMessage).isDisplayed();
        
    }

    // Click OK Button
    public void clickOk() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(okButton).click();
    }
}
