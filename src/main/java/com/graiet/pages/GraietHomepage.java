package com.graiet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import commonLibs.Interactions;

public class GraietHomepage {

    private WebDriver driver;
    private Interactions elementControl;

    // Search Elements
    @CacheLookup
    @FindBy(name = "q")
    private WebElement searchBox;

    @CacheLookup
    @FindBy(css = "button[type='submit'][title='Rechercher']")
    private WebElement searchButton;

    // Navigation Links
    @FindBy(linkText = "Se connecter")
    private WebElement loginLink;

    @FindBy(linkText = "Créer un compte")
    private WebElement createAccountLink;

    @FindBy(xpath = "//a[contains(@href, 'wishlist')]")
    private WebElement wishlistLink;

    @FindBy(xpath = "//a[contains(@href, 'checkout/cart')]")
    private WebElement cartLink;

    @FindBy(xpath = "//span[@class='counter qty']")
    private WebElement cartCounter;

    // Footer Links
    @FindBy(linkText = "Nos Magasins")
    private WebElement storeLocatorLink;

    @FindBy(linkText = "Contactez-nous")
    private WebElement contactLink;

    @FindBy(xpath = "//a[contains(@href, 'whatsapp')]")
    private WebElement whatsappLink;

    public GraietHomepage(WebDriver driver) {
        this.driver = driver;
        elementControl = new Interactions(driver);
        PageFactory.initElements(driver, this);
    }

    public void searchProduct(String keyword) throws Exception {
        elementControl.clearText(searchBox);
        elementControl.setText(searchBox, keyword);
        elementControl.clickElement(searchButton);
    }

    public boolean isSearchResultDisplayed(String keyword) {
        String pageSource = driver.getPageSource().toLowerCase();
        String url = driver.getCurrentUrl().toLowerCase();
        return pageSource.contains(keyword.toLowerCase()) || url.contains(keyword.toLowerCase());
    }

    public void clickCategory(String categoryName) throws Exception {
        WebElement categoryLink = driver.findElement(
                By.xpath("//a[contains(text(), '" + categoryName + "')]"));
        elementControl.clickElement(categoryLink);
    }

    public void goToLoginPage() throws Exception {
        elementControl.clickElement(loginLink);
    }

    public void goToCart() throws Exception {
        elementControl.clickElement(cartLink);
    }

    public void goToWishlist() throws Exception {
        elementControl.clickElement(wishlistLink);
    }

    public int getCartItemCount() {
        try {
            String countText = cartCounter.getText().trim();
            return Integer.parseInt(countText);
        } catch (Exception e) {
            return 0;
        }
    }

    public void goToStoreLocator() throws Exception {
        elementControl.clickElement(storeLocatorLink);
    }

    public void contactViaWhatsApp() throws Exception {
        elementControl.clickElement(whatsappLink);
    }

    public boolean isHomepageLoaded() {
        return driver.getTitle().toLowerCase().contains("graiet");
    }
}
