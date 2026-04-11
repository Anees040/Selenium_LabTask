# EXPECTED TEST EXECUTION OUTPUT
## Reference guide for what you should see when running tests

---

## ✅ SUCCESSFUL mvn clean install OUTPUT

```
[INFO] Scanning for projects...
[INFO] 
[INFO] ---------< daraztesting:daraz-automation >----------
[INFO] Building Daraz Automation Testing 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- maven-clean-plugin:3.1.0:clean (default-clean) @ daraz-automation ---
[INFO] Deleting C:\Users\YourName\Desktop\Lab_Selenium\target
[INFO] 
[INFO] --- maven-resources-plugin:3.2.0:resources (default-resources) @ daraz-automation ---
[INFO] Using 'UTF-8' encoding to copy filtered resources.
[INFO] Copying 1 resource
[INFO] 
[INFO] --- maven-compiler-plugin:3.8.1:compile (default-compile) @ daraz-automation ---
[INFO] Changes detected - recompiling module
[INFO] Compiling 2 source files to C:\Users\YourName\Desktop\Lab_Selenium\target\classes
[INFO] 
[INFO] --- maven-resources-plugin:3.2.0:testResources (default-test-resources) @ daraz-automation ---
[INFO] Using 'UTF-8' encoding to copy filtered resources.
[INFO] Copying 1 resource
[INFO] 
[INFO] --- maven-compiler-plugin:3.8.1:testCompile (default-test-compile) @ daraz-automation ---
[INFO] Changes detected - recompiling module
[INFO] Compiling 2 source files to C:\Users\YourName\Desktop\Lab_Selenium\target\test-classes
[INFO] 
[INFO] --- maven-surefire-plugin:2.22.2:test (default-test) @ daraz-automation ---
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------

✓ WebDriver initialized successfully
========== TEST CASE 1: Open Homepage ==========
→ Navigating to: https://www.daraz.pk/
→ Page title: Daraz.pk - Latest Offers, Best Prices in Pakistan
✓ Homepage loaded successfully
✓ Page Title: Daraz.pk - Latest Offers, Best Prices in Pakistan
✓ WebDriver closed successfully

✓ WebDriver initialized successfully
========== TEST CASE 2: Search Product ==========
→ Navigating to: https://www.daraz.pk/
→ Search input found
→ Typed search query: Samsung mobile
→ Clicked search button
→ Search results loaded
→ Current URL: https://www.daraz.pk/catalog/?q=samsung%20mobile
→ Number of products found: 45
✓ Search results loaded successfully
✓ Number of results found: 45
✓ WebDriver closed successfully

✓ WebDriver initialized successfully
========== TEST CASE 3: Filter Search Results ==========
→ Navigating to: https://www.daraz.pk/
→ Typed search query: laptop
→ Search results loaded
→ Filter clicked
→ Products visible after filter: 32
✓ Filter applied successfully
✓ Product listings remain visible
✓ WebDriver closed successfully

✓ WebDriver initialized successfully
========== TEST CASE 4: Verify Product Details ==========
→ Navigating to: https://www.daraz.pk/
→ Searched for: headphones
→ Search results loaded
→ Clicked on first product
→ Product details page loaded
→ Product title found: Samsung Galaxy Buds 2 Wireless Earbuds
→ Product price found: Rs 13,999
→ Add to Cart button found
✓ Product details verified successfully
✓ Product Name: Samsung Galaxy Buds 2 Wireless Earbuds
✓ Product Price: Rs 13,999
✓ WebDriver closed successfully

✓ WebDriver initialized successfully
========== TEST CASE 5: Add Product to Cart ==========
→ Navigating to: https://www.daraz.pk/
→ Searched for: earphones
→ Search results loaded
→ Clicked on first product
→ Switched to product details tab
→ Clicked Add to Cart button
→ Success message found: Product added to cart
✓ Product added to cart successfully
✓ Cart confirmation received
✓ WebDriver closed successfully

[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 125.234 s

============================================================
TEST EXECUTION SUMMARY
============================================================

Test Counts:
  Total Tests Run:    5
  ✓ Passed:           5
  ✗ Failed:           0
  ⊘ Ignored:          0

Execution Time:     125234 ms

Pass Rate:          100.00%

------------------------------------------------------------
TEST CASE RESULTS:
------------------------------------------------------------

✓ ALL TESTS PASSED SUCCESSFULLY!

Test Cases Executed:
  ✓ Test Case 1: testOpenHomepage
  ✓ Test Case 2: testSearchProduct
  ✓ Test Case 3: testFilterSearchResults
  ✓ Test Case 4: testVerifyProductDetails
  ✓ Test Case 5: testAddProductToCart

============================================================
FINAL STATUS: ✓ SUCCESS
============================================================

[INFO] 
[INFO] --- maven-jar-plugin:3.2.0:jar (default-jar) @ daraz-automation ---
[INFO] Building jar: C:\Users\YourName\Desktop\Lab_Selenium\target\daraz-automation-1.0.0.jar
[INFO] 
[INFO] BUILD SUCCESS
[INFO] Total time:  2 minutes 15 seconds
[INFO] Finished at: 2024-04-09T14:30:45+05:00
```

---

## ❌ EXPECTED OUTPUT IF A TEST FAILS

```
========== TEST CASE 2: Search Product ==========
→ Navigating to: https://www.daraz.pk/
✗ Test failed: No such element: Unable to locate element: 
  {"method":"xpath","selector":"//input[contains(@placeholder, 'search')]"}

java.util.NoSuchElementException: Unable to locate element: 
  {"method":"xpath","selector":"//input[contains(@placeholder, 'search')]"}
	at org.openqa.selenium.remote.RemoteWebDriver.findElement(RemoteWebDriver.java:324)
	at org.openqa.selenium.support.ui.WebDriverWait.until(WebDriverWait.java:97)
	at daraztesting.DarazAutomationTest.testSearchProduct(DarazAutomationTest.java:142)
	at sun.reflect.NativeMethodAccessor.invoke(NativeMethodAccessor.java:62)

✗ WebDriver closed successfully

[INFO] Tests run: 5, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 45.123 s

============================================================
TEST EXECUTION SUMMARY
============================================================

Test Counts:
  Total Tests Run:    5
  ✓ Passed:           4
  ✗ Failed:           1
  ⊘ Ignored:          0

Pass Rate:          80.00%

------------------------------------------------------------
TEST CASE RESULTS:
------------------------------------------------------------

✗ FAILED TESTS:
------------------------------------------------------------

✗ testSearchProduct(daraztesting.DarazAutomationTest)
   Reason: Expected: at least 1 element, but found: 0
   Trace:
     java.util.NoSuchElementException: Unable to locate element
     at org.openqa.selenium.remote.RemoteWebDriver.findElement
     at org.openqa.selenium.support.ui.WebDriverWait.until
     at daraztesting.DarazAutomationTest.testSearchProduct(line 142)

============================================================
FINAL STATUS: ✗ FAILED
============================================================

[INFO] BUILD FAILURE
```

---

## ⚠️ COMMON ERROR MESSAGES AND SOLUTIONS

### Error 1: "SESSION NOT CREATED"
```
org.openqa.selenium.SessionNotCreatedException: 
session not created: This version of ChromeDriver only supports Chrome version XX
```

**Solution**: Download ChromeDriver matching your Chrome version
- Open Chrome: Menu → About Google Chrome → Check version
- Download matching ChromeDriver: https://chromedriver.chromium.org/

---

### Error 2: "TIMED OUT WAITING"
```
org.openqa.selenium.TimeoutException: 
Expected condition failed: waiting for visibility of element
```

**Solution**: 
1. Increase timeout in code: `EXPLICIT_WAIT_TIMEOUT = 20`
2. Check internet connection (Daraz.pk requires network)
3. Website may be overloaded; try again later

---

### Error 3: "NO SUCH ELEMENT"
```
java.util.NoSuchElementException: 
Unable to locate element: {"method":"xpath","selector":"//..."}}
```

**Solution**: Daraz.pk website structure changed
1. Open browser DevTools (F12)
2. Inspect the element to find new selector
3. Update the helper method in `DarazAutomationTest.java`

---

### Error 4: "ELEMENT NOT CLICKABLE"
```
org.openqa.selenium.WebDriverException: 
unknown error: Element ... is not clickable at point (...)
```

**Solution**:
1. Element may be hidden by modal/popup
2. Scroll to element: `js.executeScript("arguments[0].scrollIntoView();", element);`
3. Wait longer for element to become clickable

---

### Error 5: "BUILD FAILURE - DEPENDENCIES"
```
[ERROR] Failed to execute goal org.apache.maven.plugins:
maven-compiler-plugin:3.8.1:compile
```

**Solution**:
1. Delete target folder: `mvn clean`
2. Re-download dependencies: `mvn clean install -U`
3. Check internet connection
4. Check Maven installation: `mvn -version`

---

## 📊 EXPECTED FILE SIZES

After successful build, you should see:

```
Lab_Selenium/
├── target/
│   ├── daraz-automation-1.0.0.jar     (~2-5 MB)
│   ├── classes/
│   │   └── daraztesting/
│   │       ├── DarazAutomationTest.class    (~25 KB)
│   │       └── TestRunner.class             (~5 KB)
│   ├── test-classes/                       (~30 KB total)
│   └── surefire-reports/                   (XML test reports)
│
└── Maven downloads to:
    ~/.m2/repository/                      (~500 MB for all deps)
```

---

## 💡 TIPS FOR SUCCESSFUL TEST RUN

1. **Stable Internet**: Tests require connection to https://www.daraz.pk/
2. **Keep Browser Updated**: Update Chrome regularly
3. **Match ChromeDriver Version**: Must match your Chrome version exactly
4. **Close Other Chrome Instances**: Can interfere with WebDriver
5. **Disable Antivirus Temporarily**: Antivirus may block ChromeDriver
6. **Run as Administrator**: Windows may require admin rights
7. **Check Firewall**: May block connection to Daraz.pk
8. **Use Latest Maven**: `mvn --version` should show 3.6+

---

## 🎯 EXPECTED COMPLETION TIME

| Task | Duration |
|------|----------|
| Install Java | 5 minutes |
| Install Maven | 3 minutes |
| Download ChromeDriver | 2 minutes |
| Download dependencies (`mvn install`) | 3-5 minutes |
| Run all 5 tests | 2-3 minutes |
| **Total Setup + Execution** | **15-20 minutes** |

---

## ✅ SUCCESS INDICATORS

You have successfully set up the project when:

- [x] `mvn clean install` shows "BUILD SUCCESS"
- [x] All 5 tests execute (5 ✓ Passed, 0 ✗ Failed)
- [x] Chrome browser opens and closes automatically during tests
- [x] Console shows detailed test output with ✓ checkmarks
- [x] Total execution time: 2-3 minutes
- [x] No error messages or exceptions in output

If you see all these indicators, your lab assignment is ready for submission!

---

**Reference Guide Created**: April 2024
**For**: CSE 482 - Automated Software Testing Lab
