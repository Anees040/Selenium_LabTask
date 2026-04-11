# Daraz.pk Selenium Automation Testing

**Course**: CSE 482 - Automated Software Testing Lab  
**Author**: Muhammad Anees  
**Date**: April 10, 2026  
**Status**: Personal Work

---

## Project Overview

This Java Selenium WebDriver automation test suite contains **5 comprehensive test cases** for testing the Daraz.pk e-commerce website (https://www.daraz.pk/). The project uses industry-standard tools and follows best practices for test automation.

### Current Working Run Path (April 2026)

The project includes a browser-visible Node.js automation path that is currently the fastest to run on this machine:

- Main runnable file: `tests/daraz_test.js`
- Run command: `node tests/daraz_test.js`
- NPM shortcut: `npm test`

This path opens a real browser window and performs the 5 automation flows visually.

---

## Test Cases Summary

### **Test Case 1: `testOpenHomepage()`**
- **Purpose**: Verify that the Daraz homepage loads successfully
- **Actions**:
  - Opens Chrome browser
  - Navigates to https://www.daraz.pk/
  - Waits for page elements to load
- **Assertions**:
  - Page title contains "Daraz"
- **Output**: Prints "Homepage loaded successfully" with page title

---

### **Test Case 2: `testSearchProduct()`**
- **Purpose**: Verify the product search functionality
- **Actions**:
  - Navigates to Daraz homepage
  - Finds and interacts with search input field
  - Searches for "Samsung mobile"
  - Waits for search results to load
- **Assertions**:
  - Results page URL contains "samsung" or "q=" parameter
  - At least one product result is visible (resultCount > 0)
- **Output**: Prints number of search results found

---

### **Test Case 3: `testFilterSearchResults()`**
- **Purpose**: Verify that search result filters work correctly
- **Actions**:
  - Searches for "laptop"
  - Locates filter elements in sidebar
  - Clicks a filter option (with fallback if unavailable)
  - Waits for filtered results to load
- **Assertions**:
  - Product listings remain visible after filter
  - Results page still displays products
- **Output**: Prints "Filter applied successfully"

---

### **Test Case 4: `testVerifyProductDetails()`**
- **Purpose**: Verify that product detail pages display all required information
- **Actions**:
  - Searches for "headphones"
  - Clicks the first product in results
  - Handles new tab/window if opened
  - Waits for product page to fully load
- **Assertions**:
  - Product title (h1 element) is present and not empty
  - Product price element is present and not empty
  - "Add to Cart" button is visible and clickable
- **Output**: Prints product name and price to console

---

### **Test Case 5: `testAddProductToCart()`**
- **Purpose**: Verify that products can be added to shopping cart
- **Actions**:
  - Searches for "earphones"
  - Clicks the first product
  - Handles new tab if product opens in separate window
  - Clicks the "Add to Cart" button
  - Waits for cart confirmation/update
- **Assertions**:
  - Cart confirmation message appears OR cart count updates OR Add to Cart click succeeds
- **Output**: Prints "Product added to cart successfully"

---

## Project Structure

```
Lab_Selenium/
├── pom.xml                          # Maven configuration with dependencies
├── tests/
│   └── DarazAutomationTest.java     # Main test class with 5 test cases
├── config/                          # (For future Page Object Model configuration)
└── utilities/                       # (For future utility classes and helpers)
└── drivers/
    └── chromedriver.exe             # ChromeDriver executable (must be downloaded separately)
```

---

## Technology Stack

| Component | Version | Purpose |
|-----------|---------|---------|
| **Java** | 1.8+ | Programming language |
| **Selenium WebDriver** | 3.141.59 | Browser automation framework |
| **JUnit** | 4.13.2 | Unit testing framework |
| **ChromeDriver** | Latest | WebDriver for Chrome browser |
| **Maven** | 3.6+ | Build and dependency management |

---

## Setup Instructions

### Prerequisites
- **Java JDK 1.8 or higher** installed
- **Maven 3.6+** installed
- **Google Chrome browser** installed
- **ChromeDriver** matching your Chrome version

### Step 1: Download ChromeDriver
1. Go to [ChromeDriver Downloads](https://chromedriver.chromium.org/)
2. Download the version matching your Chrome browser version
3. Extract and place `chromedriver.exe` in a `drivers/` folder at the project root

```
Lab_Selenium/
└── drivers/
    └── chromedriver.exe
```

### Step 2: Install Dependencies
Navigate to the project root and run:
```bash
mvn clean install
```

This will download all required dependencies specified in `pom.xml`.

### Step 3: Run Tests

#### Run all tests:
```bash
mvn test
```

#### Run a specific test:
```bash
mvn test -Dtest=DarazAutomationTest#testOpenHomepage
```

#### Run with IDE (Eclipse, IntelliJ IDEA):
1. Import project as "Existing Maven Project"
2. Right-click `DarazAutomationTest.java`
3. Select "Run As" → "JUnit Test"

---

## Key Features

### Explicit Waits
- **WebDriverWait** with 15-second timeout for all critical elements
- Waits for elements to be visible, clickable, or present before interaction
- Significantly more reliable than implicit waits or Thread.sleep()

### Implicit Waits
- 10-second fallback implicit wait set globally
- Acts as safety net if explicit waits fail

### Robust Locator Strategies
- Multiple selector fallbacks for dynamic elements
- Primary selectors: XPath with `contains()` for flexible element matching
- Secondary selectors: CSS classes and data attributes
- Tertiary selectors: Generic fallbacks (e.g., header inputs, button types)

### Error Handling
- Comprehensive try-catch blocks in all test methods
- Detailed error messages printed to console
- Test assertions provide clear failure reasons
- Graceful handling of optional elements (filters, new tabs)

### Best Practices
- `@Before` initialization: One driver per test (test isolation)
- `@After` cleanup: Driver properly closed after each test
- Maximized browser window for consistent visibility
- Descriptive console output with checkmarks (✓) and crosses (✗)
- Thread.sleep() only after user interactions (page transitions)

---

## Common Issues and Solutions

### Issue: "webdriver.chrome.driver not found"
**Solution**: Ensure `drivers/chromedriver.exe` exists and path in code matches

### Issue: "Timed out waiting for element"
**Solution**: The Daraz website may have changed structure. Update selector locators in helper methods

### Issue: "Element not clickable" exception
**Solution**: Element may be hidden by overlay. Use explicit waits and scroll if needed

### Issue: Tests passing locally but failing in CI/CD
**Solution**: Add longer waits for slower CI environments by increasing EXPLICIT_WAIT_TIMEOUT value

---

## Customization Guide

### Change Wait Timeouts
Edit these constants in DarazAutomationTest.java:
```java
private static final int EXPLICIT_WAIT_TIMEOUT = 15;  // seconds
private static final int IMPLICIT_WAIT_TIMEOUT = 10;  // seconds
```

### Add New Test Cases
Follow this template:
```java
@Test
public void testNewFeature() {
    try {
        System.out.println("\n========== TEST CASE N: Feature Name ==========");
        // Test code here
        // Use wait.until() for waits
        // Use assertTrue(), assertFalse(), etc. for assertions
        System.out.println("✓ Test passed");
    } catch (Exception e) {
        System.err.println("✗ Test failed: " + e.getMessage());
        fail("Test failed");
    }
}
```

### Update Selectors
If Daraz.pk website structure changes, update the helper methods:
- `getSearchInputLocator()` - Search field selector
- `getProductListLocator()` - Product listing selector
- `getAddToCartButtonLocator()` - Cart button selector
- etc.

---

## Dependencies Breakdown

### org.seleniumhq.selenium:selenium-java:3.141.59
- Core Selenium WebDriver library
- Provides `WebDriver`, `WebElement`, `By` classes
- Supports multiple browsers (Chrome, Firefox, Safari, Edge)

### junit:junit:4.13.2
- Unit testing framework
- Provides `@Test`, `@Before`, `@After` annotations
- Provides assertion methods (`assertTrue`, `assertFalse`, `fail`)

### io.github.bonigarcia:webdrivermanager:4.6.3 (Optional)
- Automatically manages ChromeDriver versions
- Eliminates manual driver path management
- Useful for cross-platform testing

### log4j:log4j:1.2.17 (Optional)
- Logging framework for better test reporting
- Useful for debugging complex test scenarios

---

## Maven Build Commands

| Command | Purpose |
|---------|---------|
| `mvn clean` | Remove build artifacts |
| `mvn install` | Compile and install project |
| `mvn test` | Run all tests |
| `mvn clean test` | Clean build and run tests |
| `mvn package` | Create executable JAR |
| `mvn verify` | Run integration tests |

---

## References

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [JUnit 4 Documentation](https://junit.org/junit4/)
- [ChromeDriver](https://chromedriver.chromium.org/)
- [Daraz.pk](https://www.daraz.pk/)
- [Maven Documentation](https://maven.apache.org/)

---

## Notes

- **Test Execution Time**: Each test takes 10-30 seconds depending on page load times
- **Page Locators**: Daraz.pk may update CSS classes/HTML structure, requiring selector updates
- **Network Dependency**: Tests require active internet connection and access to Daraz.pk
- **Browser Version**: Ensure ChromeDriver version matches installed Chrome browser
- **Lab Submission**: Include `pom.xml`, `DarazAutomationTest.java`, and test execution screenshots

---

## Document Information

| Field | Value |
|-------|-------|
| **Author** | Muhammad Anees |
| **Created** | April 10, 2026 |
| **Course** | CSE 482 - Automated Software Testing Lab |
| **Project Type** | Personal Work - Selenium Automation Suite |
| **Framework** | Selenium WebDriver 3.x with JUnit 4 |
| **Target Application** | Daraz.pk E-commerce Platform |

---

*This is a formal project documentation. All content is authored by Muhammad Anees and intended for academic purposes.*
