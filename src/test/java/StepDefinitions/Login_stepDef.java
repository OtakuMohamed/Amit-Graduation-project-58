package StepDefinitions;

import Pages.Loginpage;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class Login_stepDef {

    WebDriver driver = hooks.getDriver();
    Loginpage loginPage = new Loginpage(driver);

    @Given("user is on the login page")
    public void user_is_on_the_login_page() {
        driver.get("https://www.saucedemo.com/v1/");
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() throws InterruptedException {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Then("user should be redirected to the homepage")
    public void user_should_be_redirected_to_the_homepage() {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"));
    }
    @When("user enters {string} and {string}")
    public void user_enters_credentials(String username, String password) throws InterruptedException {
      loginPage.login(username,password);
    }
    @Then("an error message should be displayed")
    public void error_message_should_be_displayed() {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }
}