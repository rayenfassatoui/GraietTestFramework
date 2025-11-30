package com.graiet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import commonLibs.Interactions;
import java.util.List;

public class WishlistPage {

    private WebDriver driver;
    private Interactions elementControl;

    @FindBy(css = "button.action.tocart")
    private WebElement addToCartButton;

    @FindBy(css = "button.action.delete")
    private WebElement removeButton;

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
        elementControl = new Interactions(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isWishlistEmpty() {
        try {
            String pageSource = driver.getPageSource().toLowerCase();
            return pageSource.contains("liste est vide") ||
                    pageSource.contains("wishlist is empty") ||
                    pageSource.contains("no items");
        } catch (Exception e) {
            return false;
        }
    }

    public int getWishlistItemCount() {
        try {
            List<WebElement> items = driver.findElements(
                    By.cssSelector("li.product-item"));
            return items.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void addFirstItemToCart() throws Exception {
        List<WebElement> addToCartButtons = driver.findElements(
                By.cssSelector("button.action.tocart"));
        if (!addToCartButtons.isEmpty()) {
            elementControl.clickElement(addToCartButtons.get(0));
            Thread.sleep(2000);
        }
    }

    public void removeFirstItem() throws Exception {
        List<WebElement> removeButtons = driver.findElements(
                By.cssSelector("a.action.delete"));
        if (!removeButtons.isEmpty()) {
            elementControl.clickElement(removeButtons.get(0));
            Thread.sleep(2000);
        }
    }

    public boolean isWishlistPageLoaded() {
        String url = driver.getCurrentUrl().toLowerCase();
        return url.contains("wishlist");
    }
}
