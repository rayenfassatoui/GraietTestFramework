package com.graiet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import commonLibs.Interactions;
import java.util.List;

public class ProductListingPage {

    private WebDriver driver;
    private Interactions elementControl;

    public ProductListingPage(WebDriver driver) {
        this.driver = driver;
        elementControl = new Interactions(driver);
        PageFactory.initElements(driver, this);
    }

    public void selectFirstProduct() throws Exception {
        WebElement firstProduct = driver.findElement(
                By.xpath("(//div[@class='product-item-info']//a[@class='product-item-link'])[1]"));
        elementControl.clickElement(firstProduct);
    }

    public void selectProductByIndex(int index) throws Exception {
        WebElement product = driver.findElement(
                By.xpath("(//div[@class='product-item-info']//a[@class='product-item-link'])[" + index + "]"));
        elementControl.clickElement(product);
    }

    public int getProductCount() {
        try {
            List<WebElement> products = driver.findElements(
                    By.xpath("//div[@class='product-item-info']"));
            return products.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isProductDisplayed(String productName) {
        String pageSource = driver.getPageSource().toLowerCase();
        return pageSource.contains(productName.toLowerCase());
    }

    public boolean isProductListingPageLoaded() {
        try {
            driver.findElement(By.xpath("//div[@class='product-item-info']"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
