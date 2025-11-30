# Graiet.tn Test Automation Framework

> [!IMPORTANT]
> **This framework is exclusively designed for [graiet.tn](https://www.graiet.tn/)**  
> All page objects, selectors, and tests are specifically built for the Graiet.tn e-commerce website. This framework is NOT intended for testing other websites.

Selenium-based test automation framework using Page Object Model (POM) design pattern.

## 🎯 Project Overview

This framework provides automated functional testing **exclusively for the Graiet.tn website**, covering critical user journeys including:
- Product search and browsing
- Shopping cart operations  
- User authentication
- Navigation and category browsing
- Wishlist management

## 📋 Prerequisites

- **Java 8** or higher
- **Maven 3.x** or higher
- **Edge Browser** (or Chrome/Firefox - configurable)
- **Internet connection** for accessing graiet.tn

## 🏗️ Framework Structure

```
GraietTestFramework/
├── src/
│   ├── main/java/
│   │   ├── commonLibs/
│   │   │   ├── CommonDriver.java        # Browser driver management
│   │   │   └── Interactions.java        # Element interaction utilities
│   │   └── com/graiet/pages/
│   │       ├── GraietHomepage.java      # Homepage page object
│   │       ├── ProductListingPage.java  # Search results/category pages
│   │       ├── ProductDetailPage.java   # Individual product pages
│   │       ├── CartPage.java            # Shopping cart
│   │       ├── LoginPage.java           # User login
│   │       ├── RegisterPage.java        # User registration
│   │       └── WishlistPage.java        # Wishlist management
│   └── test/java/
│       └── com/graiet/test/
│           └── GraietTest.java          # Main test class (12 tests)
├── testXmlFiles/
│   └── graietTest.xml                   # TestNG configuration
├── drivers/
│   ├── chromedriver.exe
│   ├── geckodriver.exe
│   └── msedgedriver.exe
└── pom.xml                              # Maven configuration
```

## 🧪 Test Scenarios

The framework includes **12 comprehensive functional tests**:

| # | Test Name | Description |
|---|-----------|-------------|
| 1 | `searchProductTest` | Search for "Samsung" and verify results |
| 2 | `selectAndViewProductTest` | Select product and view details |
| 3 | `addProductToCartTest` | Add product to shopping cart |
| 4 | `viewCartAndRemoveItemTest` | View cart and remove items |
| 5 | `searchAndAddToWishlistTest` | Search for "Réfrigérateur" |
| 6 | `invalidLoginTest` | Verify invalid login error handling |
| 7 | `navigateToCategoryTest` | Navigate to product category |
| 8 | `navigateToSubcategoryTest` | Navigate to subcategory (Réfrigérateur) |
| 9 | `contactWhatsAppTest` | Verify WhatsApp contact availability |
| 10 | `storeLocatorNavigationTest` | Navigate to store locator |
| 11 | `createAccountNavigationTest` | Navigate to registration page |
| 12 | `forgotPasswordNavigationTest` | Navigate to password recovery |

## 🚀 How to Run Tests

### Option 1: Using Maven (Recommended)

```bash
cd /home/rayen/project/testing/GraietTestFramework
mvn clean test
```

### Option 2: Using TestNG XML directly

```bash
mvn clean test -DsuiteXmlFile=testXmlFiles/graietTest.xml
```

### Option 3: Run specific test class

```bash
mvn clean test -Dtest=GraietTest
```

## ⚙️ Configuration

### Change Browser

Edit `GraietTest.java` line 27:

```java
// For Chrome
cmnDriver = new CommonDriver("chrome");

// For Firefox  
cmnDriver = new CommonDriver("firefox");

// For Edge (default)
cmnDriver = new CommonDriver("edge");
```

### Adjust Timeouts

Edit `GraietTest.java` lines 28-29:

```java
cmnDriver.setPageloadTimeout(60);        // Page load timeout in seconds
cmnDriver.setElementDetectionTimeout(10); // Element wait timeout in seconds
```

## 📊 Test Reports

After test execution, reports are generated in:

```
target/surefire-reports/
├── index.html              # HTML report
├── testng-results.xml      # TestNG XML results
└── emailable-report.html   # Email-friendly report
```

Open `target/surefire-reports/index.html` in a browser to view detailed test results.

## 🧩 Page Object Model (POM)

The framework follows POM design pattern for maintainability:

### Example: GraietHomepage

```java
GraietHomepage homepage = new GraietHomepage(driver);
homepage.searchProduct("Samsung");
homepage.goToCart();
homepage.goToLoginPage();
```

### Example: ProductDetailPage

```java
ProductDetailPage productPage = new ProductDetailPage(driver);
productPage.addToCart();
productPage.addToWishlist();
String title = productPage.getProductTitle();
```

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 8 | Programming language |
| Selenium WebDriver | 4.24.0 | Browser automation |
| TestNG | 7.1.0 | Test framework |
| Maven | 3.x | Build tool |
| ExtentReports | 3.1.5 | Reporting (configured) |

## ✅ Best Practices

- ✅ Page Object Model (POM) for better maintainability
- ✅ Explicit waits using WebDriverWait
- ✅ Assertions after each action
- ✅ Clear test naming conventions
- ✅ Modular and reusable code
- ✅ @BeforeClass and @AfterClass for setup/teardown

## 🐛 Troubleshooting

### Tests fail to start browser
- Verify the correct browser driver is in the `drivers/` folder
- Check driver compatibility with your browser version
- Ensure driver has execute permissions (Linux/Mac)

### Element not found errors
- Increase `elementDetectionTimeout` value
- Check if graiet.tn website structure has changed
- Verify internet connection

### Tests timeout
- Increase `pageloadTimeout` value
- Check network speed
- Verify website is accessible

## 📝 Adding New Tests

1. Create new method in `GraietTest.java`:
```java
@Test(priority = 13)
public void myNewTest() throws Exception {
    // Your test code
    Assert.assertTrue(condition, "Error message");
}
```

2. Use existing page objects or create new ones in `src/main/java/com/graiet/pages/`

3. Run tests: `mvn clean test`

## 🤝 Contributing

1. Follow existing code structure
2. Add JavaDoc comments for new methods
3. Ensure all tests pass before committing
4. Update this README for significant changes

## 📞 Support

For issues or questions about this framework:
- Review test logs in `target/surefire-reports/`
- Check browser console for JavaScript errors
- Verify graiet.tn website is accessible

## 📄 License

This is a test automation framework for educational/testing purposes.

---

**Last Updated**: November 2025  
**Framework Version**: 2.0  
**Target Website**: [graiet.tn](https://www.graiet.tn/)
