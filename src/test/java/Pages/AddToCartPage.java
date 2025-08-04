package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCartPage {
    WebDriver driver;
    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");
    By firstProductAdd = By.xpath("(//button[text()='ADD TO CART'])[1]");
    By secondProductAdd = By.xpath("(//button[text()='ADD TO CART'])[2]");
    By cartIcon = By.className("shopping_cart_link");
    By product1InCart = By.xpath("//div[text()='Sauce Labs Backpack']");
    By product2InCart = By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']");
    By checkout =By.className("checkout_button");
    By firstname = By.id("first-name");
    By lastname =By.id("last-name");
    By postalcode =By.id("postal-code");
    By Ccontinue =By.cssSelector("input.btn_primary.cart_button");
    By FinishButton =By.className("cart_button");
    By completeheader =By.className("complete-header");

    public AddToCartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

    public void addFirstProductToCart() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(firstProductAdd).click();
    }

    public void addSecondProductToCart() {
        driver.findElement(secondProductAdd).click();
    }

    public void openCart() throws InterruptedException {
        driver.findElement(cartIcon).click();
        Thread.sleep(1000);
    }
    public boolean isProduct1InCart(String sauceLabsBackpack) {
        return driver.findElement(product1InCart).isDisplayed();
    }

    public boolean isProduct2InCart(String sauceLabsBikeLight) {
        return driver.findElement(product2InCart).isDisplayed();
    }
    public void clickCheckoutButton() throws InterruptedException {
        driver.findElement(checkout).click();
        Thread.sleep(2000);
    }
    public void fillCheckoutInfo(String firstName, String lastName, String zip) {
        driver.findElement(firstname).sendKeys("Mohamed");
        driver.findElement(lastname).sendKeys("Otaku");
        driver.findElement(postalcode).sendKeys("12345");
        driver.findElement(Ccontinue).click();
    }
    public void clickFinishButton() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(FinishButton).click();
    }
    public boolean isOrderConfirmed() throws InterruptedException {
        Thread.sleep(2000);
       return driver.findElement(completeheader).isDisplayed();
    }

}