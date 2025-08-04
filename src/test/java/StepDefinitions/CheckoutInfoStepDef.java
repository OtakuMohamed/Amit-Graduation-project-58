package StepDefinitions;

import Pages.AddToCartPage;
import Pages.CheckoutPage;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class CheckoutInfoStepDef {
    WebDriver driver = hooks.getDriver();
    Loginpage loginPage = new Loginpage(driver);
   AddToCartPage addToCartPage = new AddToCartPage(driver);
    CheckoutPage checkoutPage = new CheckoutPage(driver);
    AddToCartPage cartPage = new AddToCartPage(StepDefinitions.hooks.driver);


    @When("user logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() throws InterruptedException {
        loginPage.login("standard_user", "secret_sauce");

    }

    @When("user adds a product to the cart")
    public void user_adds_a_product_to_the_cart() throws InterruptedException {
        addToCartPage.addFirstProductToCart();
        addToCartPage.addSecondProductToCart();
    }

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() throws InterruptedException {
        cartPage.openCart();
        addToCartPage.clickCheckoutButton();

    }

    @When("user fills in checkout info with {string}, {string}, {string}")
    public void user_fills_in_checkout_info(String firstName, String lastName, String postalCode) throws InterruptedException {
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
        checkoutPage.clickContinueButton();
    }



    @Then("the user should {string}")
    public void the_user_should(String result) {
        if (result.equalsIgnoreCase("show error message")) {
            String errorMsg = checkoutPage.getErrorMessage(); //
            Assert.assertTrue(errorMsg.contains("Error"));
        }
    }
}
