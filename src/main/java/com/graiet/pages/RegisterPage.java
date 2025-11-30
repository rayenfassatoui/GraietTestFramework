package com.graiet.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import commonLibs.Interactions;

public class RegisterPage {

    private WebDriver driver;
    private Interactions elementControl;

    @FindBy(id = "firstname")
    private WebElement firstNameField;

    @FindBy(id = "lastname")
    private WebElement lastNameField;

    @FindBy(id = "email_address")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "password-confirmation")
    private WebElement confirmPasswordField;

    @FindBy(xpath = "//button[@title='Créer un compte']")
    private WebElement createAccountButton;

    @FindBy(css = "div.message-success")
    private WebElement successMessage;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        elementControl = new Interactions(driver);
        PageFactory.initElements(driver, this);
    }

    public void register(String firstName, String lastName, String email, String password) throws Exception {
        elementControl.setText(firstNameField, firstName);
        elementControl.setText(lastNameField, lastName);
        elementControl.setText(emailField, email);
        elementControl.setText(passwordField, password);
        elementControl.setText(confirmPasswordField, password);
        elementControl.clickElement(createAccountButton);
        Thread.sleep(2000);
    }

    public boolean isRegistrationSuccessful() {
        try {
            String pageSource = driver.getPageSource().toLowerCase();
            return pageSource.contains("thank you") ||
                    pageSource.contains("merci") ||
                    pageSource.contains("success");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRegisterPageLoaded() {
        String url = driver.getCurrentUrl().toLowerCase();
        return url.contains("customer/account/create");
    }
}
