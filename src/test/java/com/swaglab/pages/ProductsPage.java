package com.swaglab.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductsPage extends PageObject {
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PRODUCTS']")
    private WebElement productsTitle;

    @AndroidFindBy(accessibility = "test-Item")
    private List<WebElement> productItems;

    @AndroidFindBy(xpath = "(//android.view.ViewGroup[@content-desc='test-Item'])[1]")
    private WebElement firstProduct;

    @AndroidFindBy(accessibility = "test-Menu")
    private WebElement menuButton;

    @AndroidFindBy(accessibility = "test-Cart")
    private WebElement cartButton;

    @AndroidFindBy(accessibility = "test-Item title")
    private List<WebElement> productTitles;

    @AndroidFindBy(accessibility = "test-Price")
    private List<WebElement> productPrices;

    @AndroidFindBy(accessibility = "test-ADD TO CART")
    private List<WebElement> addToCartButtons;

    public ProductsPage() {
        super();
    }

    private void initElements() {
        if (getDriver() != null) {
            PageFactory.initElements(new AppiumFieldDecorator(getDriver()), this);
        }
    }

    public boolean isProductsPageDisplayed() {
        try {
            initElements();
            waitFor(ExpectedConditions.visibilityOf(productsTitle));
            return productsTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        initElements();
        waitFor(ExpectedConditions.visibilityOf(productsTitle));
        return productsTitle.getText();
    }

    public int getProductsCount() {
        initElements();
        waitFor(ExpectedConditions.visibilityOf(firstProduct));
        waitABit(1000);
        return productItems.size();
    }

    public boolean hasProducts() {
        return getProductsCount() > 0;
    }

    public boolean hasMinimumProducts(int minimumCount) {
        return getProductsCount() >= minimumCount;
    }

    public void addProductToCart(int index) {
        initElements();
        waitFor(ExpectedConditions.visibilityOf(firstProduct));
        if (index >= 0 && index < addToCartButtons.size()) {
            waitFor(ExpectedConditions.elementToBeClickable(addToCartButtons.get(index)));
            addToCartButtons.get(index).click();
        }
    }

    public void clickMenuButton() {
        initElements();
        waitFor(ExpectedConditions.elementToBeClickable(menuButton));
        menuButton.click();
    }

    public void clickCartButton() {
        initElements();
        waitFor(ExpectedConditions.elementToBeClickable(cartButton));
        cartButton.click();
    }
}