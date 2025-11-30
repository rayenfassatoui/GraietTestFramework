package com.graiet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import commonLibs.Interactions;
import java.util.List;

public class CartPage {

    private WebDriver driver;
    private Interactions elementControl;

    @FindBy(css = "button.action.delete")
    private WebElement deleteButton;

    @FindBy(css = "input.qty")
    private WebElement quantityField;

    @FindBy(css = "button.update")
    private WebElement updateButton;

    @FindBy(xpath = "//button[contains(@class, 'checkout')]")
    private WebElement checkoutButton;

    @FindBy(css = "div.cart-empty")
    private WebElement emptyCartMessage;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        elementControl = new Interactions(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isCartEmpty() {
        try {
            String pageSource = driver.getPageSource().toLowerCase();
            return pageSource.contains("panier est vide") ||
                    pageSource.contains("cart is empty") ||
                    pageSource.contains("no items");
        } catch (Exception e) {
            return false;
        }
    }

    public int getCartItemCount() {
        try {
            List<WebElement> items = driver.findElements(
                    By.cssSelector("tbody.cart.item"));
            return items.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void removeFirstItem() throws Exception {
        List<WebElement> deleteButtons = driver.findElements(
                By.cssSelector("a.action.delete"));
        if (!deleteButtons.isEmpty()) {
            elementControl.clickElement(deleteButtons.get(0));
            Thread.sleep(2000);
        }
    }

    public void updateQuantity(int newQuantity) throws Exception {
        elementControl.clearText(quantityField);
        elementControl.setText(quantityField, String.valueOf(newQuantity));
        elementControl.clickElement(updateButton);
        Thread.sleep(2000);
    }

    public void proceedToCheckout() throws Exception {
        elementControl.clickElement(checkoutButton);
    }

    public boolean isProductInCart(String productName) {
        String pageSource = driver.getPageSource().toLowerCase();
        return pageSource.contains(productName.toLowerCase());
    }

    public boolean isCartPageLoaded() {
        String url = driver.getCurrentUrl().toLowerCase();
        String title = driver.getTitle().toLowerCase();
        return url.contains("checkout/cart") || title.contains("panier");
    }
}
