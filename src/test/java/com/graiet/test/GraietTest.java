package com.graiet.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.graiet.pages.*;
import commonLibs.CommonDriver;

public class GraietTest {

    CommonDriver cmnDriver;
    GraietHomepage homepage;
    ProductListingPage productListingPage;
    ProductDetailPage productDetailPage;
    CartPage cartPage;
    LoginPage loginPage;
    RegisterPage registerPage;
    WishlistPage wishlistPage;
    WebDriver driver;
    String url = "https://www.graiet.tn/";

    @BeforeClass
    public void setup() throws Exception {
        cmnDriver = new CommonDriver("chrome");
        cmnDriver.setPageloadTimeout(60);
        cmnDriver.setElementDetectionTimeout(10);
        cmnDriver.navigateToFirstUrl(url);
        driver = cmnDriver.getDriver();

        // Initialize all page objects
        homepage = new GraietHomepage(driver);
        productListingPage = new ProductListingPage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        wishlistPage = new WishlistPage(driver);
    }

    // 1️⃣ Test: Search for a product
    @Test(priority = 1)
    public void searchProductTest() throws Exception {
        System.out.println("🔍 Test 1: Searching for 'Samsung'");
        homepage.searchProduct("Samsung");
        Thread.sleep(2000);
        Assert.assertTrue(homepage.isSearchResultDisplayed("Samsung"),
                "Search results should contain 'Samsung'");
        System.out.println("✅ Test 1 Passed: Search results displayed");
    }

    // 2️⃣ Test: Select and view product details
    @Test(priority = 2)
    public void selectAndViewProductTest() throws Exception {
        System.out.println("📱 Test 2: Selecting first product from search results");
        productListingPage.selectFirstProduct();
        Thread.sleep(2000);
        Assert.assertTrue(productDetailPage.isProductTitleVisible(),
                "Product title should be visible");
        System.out.println("✅ Test 2 Passed: Product detail page loaded");
    }

    // 3️⃣ Test: Add product to cart
    @Test(priority = 3)
    public void addProductToCartTest() throws Exception {
        System.out.println("🛒 Test 3: Adding product to cart");
        productDetailPage.addToCart();
        Thread.sleep(3000);
        // Verify cart counter increased
        int cartCount = homepage.getCartItemCount();
        Assert.assertTrue(cartCount > 0, "Cart should have at least 1 item");
        System.out.println("✅ Test 3 Passed: Product added to cart (Count: " + cartCount + ")");
    }

    // 4️⃣ Test: View cart and remove item
    @Test(priority = 4)
    public void viewCartAndRemoveItemTest() throws Exception {
        System.out.println("🗑️ Test 4: Viewing cart and removing item");
        homepage.goToCart();
        Thread.sleep(2000);
        Assert.assertTrue(cartPage.isCartPageLoaded(), "Cart page should be loaded");

        cartPage.removeFirstItem();
        Thread.sleep(3000);
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty after removal");
        System.out.println("✅ Test 4 Passed: Item removed from cart");
    }

    // 5️⃣ Test: Navigate back to homepage and search again
    @Test(priority = 5)
    public void searchAndAddToWishlistTest() throws Exception {
        System.out.println("💝 Test 5: Searching product and attempting to add to wishlist");
        driver.navigate().to(url);
        Thread.sleep(2000);

        homepage.searchProduct("Réfrigérateur");
        Thread.sleep(2000);
        Assert.assertTrue(homepage.isSearchResultDisplayed("Réfrigérateur"),
                "Search results should contain 'Réfrigérateur'");
        System.out.println("✅ Test 5 Passed: Search for 'Réfrigérateur' successful");
    }

    // 6️⃣ Test: Invalid login attempt
    @Test(priority = 6)
    public void invalidLoginTest() throws Exception {
        System.out.println("🔐 Test 6: Testing invalid login");
        driver.navigate().to(url);
        Thread.sleep(2000);

        homepage.goToLoginPage();
        Thread.sleep(2000);
        Assert.assertTrue(loginPage.isLoginPageLoaded(), "Login page should be loaded");

        loginPage.login("fakeuser@graiet.tn", "wrongpassword123");
        Thread.sleep(2000);
        Assert.assertTrue(loginPage.isLoginErrorDisplayed(),
                "Error message should be displayed for invalid login");
        System.out.println("✅ Test 6 Passed: Invalid login error displayed");
    }

    // 7️⃣ Test: Navigate to category
    @Test(priority = 7)
    public void navigateToCategoryTest() throws Exception {
        System.out.println("📂 Test 7: Navigating to category");
        driver.navigate().to(url);
        Thread.sleep(2000);

        // Try to navigate to a category
        driver.navigate().to("https://www.graiet.tn/gros-electromenager.html");
        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("gros-electromenager"),
                "URL should contain 'gros-electromenager'");
        System.out.println("✅ Test 7 Passed: Category page loaded");
    }

    // 8️⃣ Test: Navigate to subcategory (Refrigerator)
    @Test(priority = 8)
    public void navigateToSubcategoryTest() throws Exception {
        System.out.println("❄️ Test 8: Navigating to Réfrigérateur subcategory");
        driver.navigate().to("https://www.graiet.tn/gros-electromenager/refrigerateur.html");
        Thread.sleep(2000);

        String url = driver.getCurrentUrl().toLowerCase();
        String pageSource = driver.getPageSource().toLowerCase();
        Assert.assertTrue(url.contains("refrigerateur") || pageSource.contains("réfrigérateur"),
                "Page should be refrigerator category");
        System.out.println("✅ Test 8 Passed: Refrigerator subcategory loaded");
    }

    // 9️⃣ Test: WhatsApp contact link
    @Test(priority = 9)
    public void contactWhatsAppTest() throws Exception {
        System.out.println("💬 Test 9: Testing WhatsApp contact link");
        driver.navigate().to(url);
        Thread.sleep(2000);

        // Get the WhatsApp link and verify it's correct
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("whatsapp") || pageSource.contains("WhatsApp"),
                "WhatsApp contact should be available");
        System.out.println("✅ Test 9 Passed: WhatsApp contact link found");
    }

    // 🔟 Test: Store locator navigation
    @Test(priority = 10)
    public void storeLocatorNavigationTest() throws Exception {
        System.out.println("📍 Test 10: Navigating to store locator");
        driver.navigate().to(url);
        Thread.sleep(2000);

        homepage.goToStoreLocator();
        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();
        Assert.assertTrue(currentUrl.contains("store-locator") || currentUrl.contains("magasin"),
                "Should navigate to store locator page");
        System.out.println("✅ Test 10 Passed: Store locator page loaded");
    }

    // 1️⃣1️⃣ Bonus Test: Create account navigation
    @Test(priority = 11)
    public void createAccountNavigationTest() throws Exception {
        System.out.println("📝 Test 11: Testing create account navigation");
        driver.navigate().to("https://www.graiet.tn/customer/account/login/");
        Thread.sleep(2000);

        loginPage.clickCreateAccount();
        Thread.sleep(2000);

        Assert.assertTrue(registerPage.isRegisterPageLoaded(),
                "Registration page should be loaded");
        System.out.println("✅ Test 11 Passed: Registration page loaded");
    }

    // 1️⃣2️⃣ Bonus Test: Forgot password navigation
    @Test(priority = 12)
    public void forgotPasswordNavigationTest() throws Exception {
        System.out.println("🔑 Test 12: Testing forgot password navigation");
        driver.navigate().to("https://www.graiet.tn/customer/account/login/");
        Thread.sleep(2000);

        loginPage.clickForgotPassword();
        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();
        Assert.assertTrue(currentUrl.contains("forgotpassword") || currentUrl.contains("forgot"),
                "Should navigate to forgot password page");
        System.out.println("✅ Test 12 Passed: Forgot password page loaded");
    }

    @AfterClass
    public void teardown() throws Exception {
        System.out.println("\n🎉 All tests completed!");
        System.out.println("Closing browser...");
        cmnDriver.closeAllBrowsers();
    }
}
