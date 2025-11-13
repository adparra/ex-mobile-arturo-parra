package com.swaglab.stepdefinitions;

import com.swaglab.pages.LoginPage;
import com.swaglab.pages.ProductsPage;
import com.swaglab.utils.JsonDataReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import net.serenitybdd.core.Serenity;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private final LoginPage loginPage;
    private final ProductsPage productsPage;

    public LoginSteps() {
        this.loginPage = new LoginPage();
        this.productsPage = new ProductsPage();
    }

    @Given("the user is on the SwagLabs login screen")
    public void theUserIsOnTheSwagLabsLoginScreen() {
        loginPage.open();
        assertThat(loginPage.isLoginPageDisplayed())
                .as("The login page should be visible")
                .isTrue();

        Serenity.recordReportData()
                .withTitle("Login Screen")
                .andContents("User accessed the login screen");
    }

    @When("the user enters credentials for user type {string}")
    public void theUserEntersCredentialsForUserType(String userType) {
        Map<String, String> credentials = JsonDataReader.getUserCredentials(userType);
        String username = credentials.get("username");
        String password = credentials.get("password");

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

        Serenity.recordReportData()
                .withTitle("Credentials Entered")
                .andContents("Username: " + username + "\nType: " + userType);
    }

    @When("the user enters username {string} and password {string}")
    public void theUserEntersUsernameAndPassword(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

        Serenity.recordReportData()
                .withTitle("Credentials Entered")
                .andContents("Username: " + username);
    }

    @And("the user taps the login button")
    public void theUserTapsTheLoginButton() {
        loginPage.clickLoginButton();
        Serenity.recordReportData()
                .withTitle("Action")
                .andContents("User tapped the login button");
    }

    @Then("the user should see the products screen")
    public void theUserShouldSeeTheProductsScreen() {
        assertThat(productsPage.isProductsPageDisplayed())
                .as("The products page should be visible after successful login")
                .isTrue();

        Serenity.recordReportData()
                .withTitle("Successful Validation")
                .andContents("User successfully accessed the products screen");
    }

    @And("the screen title should be {string}")
    public void theScreenTitleShouldBe(String expectedTitle) {
        String actualTitle = productsPage.getPageTitle();

        assertThat(actualTitle)
                .as("The products page title")
                .isEqualTo(expectedTitle);

        Serenity.recordReportData()
                .withTitle("Title Validation")
                .andContents("Expected title: " + expectedTitle + "\nActual title: " + actualTitle);
    }

    @And("there should be at least {int} product in the list")
    public void thereShouldBeAtLeastProductInTheList(int minimumProducts) {
        int actualProductsCount = productsPage.getProductsCount();

        assertThat(productsPage.hasMinimumProducts(minimumProducts))
                .as("There should be at least " + minimumProducts + " product(s) in the list")
                .isTrue();

        assertThat(actualProductsCount)
                .as("Number of products")
                .isGreaterThanOrEqualTo(minimumProducts);

        Serenity.recordReportData()
                .withTitle("Products Validation")
                .andContents("Products found: " + actualProductsCount +
                        "\nMinimum expected: " + minimumProducts);
    }

    @And("there should be at least {int} products in the list")
    public void thereShouldBeAtLeastProductsInTheList(int minimumProducts) {
        thereShouldBeAtLeastProductInTheList(minimumProducts);
    }

    @Then("the user should see an error message")
    public void theUserShouldSeeAnErrorMessage() {
        assertThat(loginPage.isErrorMessageDisplayed())
                .as("An error message should be displayed")
                .isTrue();

        String errorMessage = loginPage.getErrorMessage();

        Serenity.recordReportData()
                .withTitle("Error Message")
                .andContents("Error displayed: " + errorMessage);
    }

    @And("the message should contain {string}")
    public void theMessageShouldContain(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();

        assertThat(actualMessage)
                .as("The error message")
                .contains(expectedMessage);

        Serenity.recordReportData()
                .withTitle("Message Validation")
                .andContents("Expected message: " + expectedMessage +
                        "\nActual message: " + actualMessage);
    }
}