package StepDefinitions;

import Pages.AddToCartPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class AddToCartStepDef {

    AddToCartPage cartPage = new AddToCartPage(StepDefinitions.hooks.driver);

    @Given("user is logged in")
    public void user_is_logged_in() throws InterruptedException {
        cartPage.login("standard_user", "secret_sauce");
    }

    @When("user adds the first product to the cart")
    public void user_adds_the_first_product_to_the_cart() throws InterruptedException {
        cartPage.addFirstProductToCart();
    }

    @Then("the first product should appear in the shopping cart")
    public void first_product_should_appear() throws InterruptedException {
        cartPage.openCart();
        Assert.assertTrue(cartPage.isProduct1InCart("Sauce Labs Backpack"));
    }

    @When("user adds the second product to the cart")
    public void user_adds_the_second_product_to_the_cart() {
        cartPage.addSecondProductToCart();
    }

    @Then("the second product should appear in the shopping cart")
    public void second_product_should_appear() throws InterruptedException {
        cartPage.openCart();
        Assert.assertTrue(cartPage.isProduct2InCart("Sauce Labs Bike Light"));
    }

    @And("user opens the cart")
    public void user_opens_the_cart() throws InterruptedException {
        cartPage.openCart();
    }
    @Then("user should see both products in the cart")
    public void user_should_see_both_products_in_the_cart() throws InterruptedException {
        cartPage.openCart();
        Assert.assertTrue(cartPage.isProduct1InCart("Sauce Labs Backpack"));
        Assert.assertTrue(cartPage.isProduct2InCart("Sauce Labs Bolt T-Shirt"));
    }
    @And("user clicks on the checkout button")
    public void user_clicks_on_the_checkout_button() throws InterruptedException {
        cartPage.clickCheckoutButton();
    }
    @And("user enters checkout information")
    public void user_enters_checkout_information() {
        cartPage.fillCheckoutInfo("Mohamed", "Otaku", "12345");
    }
    @And("user clicks on finish button")
    public void user_clicks_on_finish_button() throws InterruptedException {
        cartPage.clickFinishButton();
    }
    @Then("user should see order confirmation message")
    public void user_should_see_order_confirmation_message() throws InterruptedException {
        Assert.assertTrue(cartPage.isOrderConfirmed());
    }



}