package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DriverFactory;

import java.util.Random;

import static org.junit.Assert.assertTrue;

public class StepDefinitions {

    WebDriver driver = DriverFactory.getDriver();
    String username;
    String password = "Password123";

    HomePage homePage = new HomePage(driver);
    SignupPage signupPage = new SignupPage(driver);
    LoginPage loginPage = new LoginPage(driver);
    ProductPage productPage = new ProductPage(driver);
    CartPage cartPage = new CartPage(driver);
    OrderPage orderPage = new OrderPage(driver);

    @Given("the user is on Demoblaze home page")
    public void openHomePage() throws InterruptedException {
        driver.get("https://www.demoblaze.com");
        Thread.sleep(2000);
    }

    @When("the user signs up with a new username and password")
    public void signupNewUser() throws InterruptedException {
        username = "user" + new Random().nextInt(10000);
        homePage.clickSignup();
        Thread.sleep(2000);
        signupPage.enterUsername(username);
        signupPage.enterPassword(password);
        signupPage.clickSignup();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        Thread.sleep(1000);
    }

    @When("the user logs in with the same credentials")
    public void loginWithSameAccount() throws InterruptedException {
        homePage.clickLogin();
        Thread.sleep(2000);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        Thread.sleep(3000);
        String welcomeText = loginPage.getWelcomeText();
        assertTrue("Login failed!", welcomeText.contains(username));
    }

    @When("the user clicks on {string} category")
    public void clickCategory(String category) throws InterruptedException {
        homePage.selectCategory(category);
        Thread.sleep(2000);
    }

    @When("the user adds the first product to the cart")
    public void addProductToCart() throws InterruptedException {
        productPage.clickFirstProduct();
        Thread.sleep(2000);
        productPage.clickAddToCart();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        Thread.sleep(1000);
    }

    @When("the user goes to the cart page")
    public void goToCartPage() throws InterruptedException {
        homePage.goToCart();
        Thread.sleep(3000);
    }

    @When("the user places an order with name {string} and country {string} and city {string}")
    public void placeOrder(String name, String country,String city) throws InterruptedException {
        cartPage.clickPlaceOrder();
        Thread.sleep(2000);
        orderPage.fillOrderDetails(name, country,city);
        Thread.sleep(1000);
        orderPage.clickPurchase();
        Thread.sleep(3000);
    }

    @Then("the order should be placed successfully")
    public void verifyOrderPlaced() throws InterruptedException {
        assertTrue(orderPage.isOrderConfirmed());
        orderPage.clickOk();
        Thread.sleep(1000);
    }
}
