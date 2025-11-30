package com.graiet.pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import commonLibs.Interactions;

public class ProductDetailPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Interactions elementControl;

    @FindBy(css = "h1.page-title span")
    private WebElement productTitle;

    @FindBy(css = "span.price")
    private WebElement productPrice;

    @CacheLookup
    @FindBy(id = "product-addtocart-button")
    private WebElement addToCartButton;

    @FindBy(xpath = "//a[contains(@class, 'towishlist')]")
    private WebElement addToWishlistButton;

    @FindBy(xpath = "//a[contains(@class, 'tocompare')]")
    private WebElement addToCompareButton;

    public ProductDetailPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        elementControl = new Interactions(driver);
        PageFactory.initElements(driver, this);
    }

    public String getProductTitle() {
        try {
            wait.until(ExpectedConditions.visibilityOf(productTitle));
            return productTitle.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getProductPrice() {
        try {
            return productPrice.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public void addToCart() throws Exception {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        elementControl.clickElement(addToCartButton);
        Thread.sleep(2000); // Wait for cart update
    }

    public void addToWishlist() throws Exception {
        elementControl.clickElement(addToWishlistButton);
        Thread.sleep(1000);
    }

    public void addToCompare() throws Exception {
        elementControl.clickElement(addToCompareButton);
        Thread.sleep(1000);
    }

    public boolean isProductTitleVisible() {
        try {
            return productTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddToCartButtonVisible() {
        try {
            return addToCartButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
