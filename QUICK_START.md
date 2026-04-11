# DARAZ AUTOMATION TEST SUITE - QUICK START GUIDE

## CSE 482 - Automated Software Testing Lab
---

## 📋 PREREQUISITE CHECKLIST

Before running tests, ensure you have:

- [ ] **Java Development Kit (JDK) 1.8 or higher**
  - Check: Open terminal and run `java -version`
  - Download: https://www.oracle.com/java/technologies/downloads/

- [ ] **Maven 3.6 or higher**
  - Check: Run `mvn -version`
  - Download: https://maven.apache.org/download.cgi

- [ ] **Google Chrome Browser** (latest version)
  - Download: https://www.google.com/chrome/

- [ ] **ChromeDriver** (matching your Chrome version)
  - Download: https://chromedriver.chromium.org/
  - Extract to: `Lab_Selenium/drivers/chromedriver.exe`

- [ ] **Project Files**
  - `pom.xml` - Maven configuration
  - `tests/DarazAutomationTest.java` - Main test class
  - `tests/TestRunner.java` - Test runner
  - `config/test.properties` - Configuration
  - `README.md` - Full documentation

---

## ⚙️ INSTALLATION STEPS

### Step 1: Verify Java Installation
```bash
java -version
# Expected output: java version "1.8.x" or higher
```

### Step 2: Verify Maven Installation
```bash
mvn -version
# Expected output: Apache Maven 3.6.x or higher
```

### Step 3: Download ChromeDriver
1. Visit https://chromedriver.chromium.org/
2. Click "Download" for your Chrome version
3. Extract the ZIP file: `chromedriver.exe`
4. Create folder: `Lab_Selenium/drivers/`
5. Place `chromedriver.exe` inside this folder

### Step 4: Download Project Dependencies
Navigate to the `Lab_Selenium` folder in terminal and run:
```bash
mvn clean install
```

This will:
- Download Selenium WebDriver 3.141.59
- Download JUnit 4.13.2
- Download other required dependencies
- Compile the test class

Wait for the build to complete (should see "BUILD SUCCESS").

---

## 🚀 RUNNING TESTS

### Option A: Run All Tests (Recommended for Lab)

**Using Maven:**
```bash
mvn test
```

**Using TestRunner Class:**
```bash
mvn exec:java -Dexec.mainClass="daraztesting.TestRunner"
```

### Option B: Run Specific Test Case

**Test Case 1:**
```bash
mvn test -Dtest=DarazAutomationTest#testOpenHomepage
```

**Test Case 2:**
```bash
mvn test -Dtest=DarazAutomationTest#testSearchProduct
```

**Test Case 3:**
```bash
mvn test -Dtest=DarazAutomationTest#testFilterSearchResults
```

**Test Case 4:**
```bash
mvn test -Dtest=DarazAutomationTest#testVerifyProductDetails
```

**Test Case 5:**
```bash
mvn test -Dtest=DarazAutomationTest#testAddProductToCart
```

### Option C: Run from IDE

**IntelliJ IDEA:**
1. Open `DarazAutomationTest.java`
2. Right-click on class name → "Run 'DarazAutomationTest...'"
3. Or right-click on specific test method → "Run 'testXxx()'"

**Eclipse:**
1. Open `DarazAutomationTest.java`
2. Right-click → "Run As" → "JUnit Test"
3. Or right-click on @Test method → "Run As" → "JUnit Test"

**VS Code:**
1. Install "Test Explorer UI" extension
2. Open test file
3. Click test icon in toolbar
4. Click ▶️ (play) button to run tests

---

## 📊 UNDERSTANDING TEST OUTPUT

### Successful Test Run
```
========== TEST CASE 1: Open Homepage ==========
→ Navigating to: https://www.daraz.pk/
→ Page title: Daraz.pk - ...
✓ Homepage loaded successfully
✓ Page Title: Daraz.pk - ...
```

### Test Result Summary
```
Tests run: 5
Passed: ✓ 5
Failed: ✗ 0
Ignored: 0
Pass Rate: 100.00%
```

### If a Test Fails
```
✗ Test failed: java.util.NoSuchElementException: Unable to locate element
  (indicates element selector doesn't match current page structure)
```

---

## 🔧 TROUBLESHOOTING

### Problem: "chromedriver.exe not found"
**Solution:**
1. Verify `drivers/chromedriver.exe` exists
2. Check file permissions (make executable on Linux/Mac)
3. Ensure correct Chrome version matching ChromeDriver version

### Problem: "Element not found" (NoSuchElementException)
**Solution:**
1. Daraz.pk website structure may have changed
2. Edit helper methods in `DarazAutomationTest.java`
3. Update XPath/CSS selectors using browser DevTools
4. Right-click element → "Inspect" to find selector

### Problem: "Timed out waiting for element"
**Solution:**
1. Increase timeout values in `DarazAutomationTest.java`:
   ```java
   private static final int EXPLICIT_WAIT_TIMEOUT = 20;  // increase from 15
   ```
2. Check internet connection (Daraz.pk requires network)
3. Website may be slow; try running again

### Problem: "BUILD FAILURE" during `mvn clean install`
**Solution:**
1. Delete `target/` folder: `mvn clean`
2. Check internet connection (downloading dependencies)
3. Verify Java version: `java -version`
4. Try: `mvn clean install -U` (update dependencies)

### Problem: Tests run but browser doesn't open
**Solution:**
1. Check Chrome installation path
2. Antivirus may be blocking ChromeDriver
3. Add exception in antivirus settings
4. Check if SeleniumManager is available

### Problem: "Port already in use"
**Solution:**
1. Close other Chrome instances
2. Wait 30 seconds and try again
3. Restart WebDriver: `driver.quit()` in @After

---

## 📁 PROJECT STRUCTURE AFTER SETUP

```
Lab_Selenium/
├── pom.xml                          # Maven configuration ✓
├── README.md                        # Full documentation
├── QUICK_START.md                   # This file
├── .gitignore                       # Git ignore rules
│
├── src/                             # Source code (optional structure)
│   └── main/java/daraztesting/     # Package directory
│
├── tests/                           # Test classes
│   ├── DarazAutomationTest.java    # Main test class ✓
│   └── TestRunner.java              # Test runner ✓
│
├── config/                          # Configuration files
│   └── test.properties              # Test configuration
│
├── utilities/                       # Utility classes (future)
│   └── (empty for now)
│
├── drivers/                         # WebDriver executables
│   └── chromedriver.exe             # ⬇️ DOWNLOAD AND PLACE HERE
│
└── target/                          # Generated by Maven
    ├── classes/                     # Compiled classes
    ├── test-classes/
    ├── surefire-reports/            # Test reports
    └── screenshots/                 # Failed test screenshots
```

---

## ✅ VERIFICATION CHECKLIST

After completing installation:

- [ ] `java -version` shows 1.8 or higher
- [ ] `mvn -version` shows 3.6 or higher
- [ ] `Lab_Selenium/drivers/chromedriver.exe` exists
- [ ] `mvn clean install` completes with "BUILD SUCCESS"
- [ ] `mvn test` executes all 5 tests
- [ ] Chrome browser opens and closes automatically during tests
- [ ] All 5 tests show "✓ PASSED" or appropriate "✗ FAILED" messages

---

## 🎯 FOR LAB SUBMISSION

Include these files in your submission:
1. ✓ `pom.xml`
2. ✓ `tests/DarazAutomationTest.java`
3. ✓ `tests/TestRunner.java`
4. ✓ `README.md`
5. ✓ `config/test.properties`
6. ✓ `QUICK_START.md` (this file)
7. ✓ Screenshot showing test execution results
8. ⚠️ DO NOT include: `target/`, `.idea/`, or `drivers/chromedriver.exe`

---

## 📞 ADDITIONAL RESOURCES

- **Selenium Documentation**: https://www.selenium.dev/documentation/
- **JUnit 4 Guide**: https://junit.org/junit4/
- **Maven Guide**: https://maven.apache.org/guides/
- **ChromeDriver**: https://chromedriver.chromium.org/
- **Daraz.pk**: https://www.daraz.pk/

---

## 📝 NOTES

- Tests require **active internet connection** (connects to Daraz.pk)
- Each test takes **10-30 seconds** to execute
- Total suite execution time: **1-2 minutes**
- Tests are independent - can run in any order
- Browser opens and closes automatically
- No manual interaction required

---

**Last Updated**: April 2024
**Course**: CSE 482 - Automated Software Testing
**University**: [Your University Name]
