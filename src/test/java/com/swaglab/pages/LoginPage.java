package com.swaglab.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class LoginPage extends PageObject {

    @AndroidFindBy(accessibility = "test-Username")
    private WebElement usernameField;

    @AndroidFindBy(accessibility = "test-Password")
    private WebElement passwordField;

    @AndroidFindBy(accessibility = "test-LOGIN")
    private WebElement loginButton;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-Error message']/android.widget.TextView")
    private WebElement errorMessage;

    public LoginPage() {
        super();
    }

    private void initElements() {
        if (getDriver() != null) {
            PageFactory.initElements(new AppiumFieldDecorator(getDriver()), this);
        }
    }

    public boolean isLoginPageDisplayed() {
        initElements();
        waitFor(ExpectedConditions.visibilityOf(usernameField));
        return usernameField.isDisplayed() && passwordField.isDisplayed();
    }

    public void enterUsername(String username) {
        initElements();
        waitFor(ExpectedConditions.visibilityOf(usernameField));
        usernameField.clear();
        usernameField.sendKeys(username);
        hideKeyboard();
    }

    public void enterPassword(String password) {
        initElements();
        waitFor(ExpectedConditions.visibilityOf(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
        hideKeyboard();
    }

    public void clickLoginButton() {
        initElements();
        waitFor(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
        waitABit(2000);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();

    }

    public String getErrorMessage() {
        initElements();
        waitFor(ExpectedConditions.visibilityOf(errorMessage));
        return errorMessage.getText();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            initElements();
            waitFor(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private void hideKeyboard() {
        try {
            waitABit(500);
        } catch (Exception e) {}
    }
}
