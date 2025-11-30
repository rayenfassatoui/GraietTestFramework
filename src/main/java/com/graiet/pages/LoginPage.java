package com.graiet.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import commonLibs.Interactions;

public class LoginPage {

    private WebDriver driver;
    private Interactions elementControl;

    @CacheLookup
    @FindBy(id = "email")
    private WebElement emailField;

    @CacheLookup
    @FindBy(id = "pass")
    private WebElement passwordField;

    @FindBy(id = "send2")
    private WebElement loginButton;

    @FindBy(linkText = "Créer un compte")
    private WebElement createAccountLink;

    @FindBy(linkText = "Mot de passe oublié ?")
    private WebElement forgotPasswordLink;

    @FindBy(css = "div.message-error")
    private WebElement errorMessage;

    @FindBy(xpath = "//button[contains(@class, 'google')]")
    private WebElement googleLoginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        elementControl = new Interactions(driver);
        PageFactory.initElements(driver, this);
    }

    public void login(String email, String password) throws Exception {
        elementControl.setText(emailField, email);
        elementControl.setText(passwordField, password);
        elementControl.clickElement(loginButton);
        Thread.sleep(2000);
    }

    public boolean isLoginErrorDisplayed() {
        try {
            String pageSource = driver.getPageSource().toLowerCase();
            return pageSource.contains("incorrect") ||
                    pageSource.contains("invalid") ||
                    pageSource.contains("erreur") ||
                    pageSource.contains("incorrect");
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCreateAccount() throws Exception {
        elementControl.clickElement(createAccountLink);
    }

    public void clickForgotPassword() throws Exception {
        elementControl.clickElement(forgotPasswordLink);
    }

    public void loginWithGoogle() throws Exception {
        if (googleLoginButton != null && googleLoginButton.isDisplayed()) {
            elementControl.clickElement(googleLoginButton);
        }
    }

    public boolean isLoginPageLoaded() {
        String url = driver.getCurrentUrl().toLowerCase();
        return url.contains("customer/account/login");
    }
}
