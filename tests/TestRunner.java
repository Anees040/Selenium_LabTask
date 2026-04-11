package daraztesting;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import java.text.SimpleDateFormat;
import java.util.Date;


public class TestRunner {
    
    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DARAZ.PK AUTOMATION TEST SUITE");
        System.out.println("CSE 482 - Automated Software Testing Lab");
        System.out.println("=".repeat(60));
        
        // Print execution timestamp
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        System.out.println("Test Execution Started: " + timestamp);
        System.out.println("Target Application: https://www.daraz.pk/");
        System.out.println("Browser: Google Chrome");
        System.out.println("Test Framework: JUnit 4 with Selenium WebDriver 3.x");
        System.out.println("-".repeat(60));
        
        // Run the test suite
        Result result = JUnitCore.runClasses(DarazAutomationTest.class);
        
        // Print execution summary
        printTestSummary(result);
    }
    
    /**
     * Prints detailed test execution summary and results
     */
    private static void printTestSummary(Result result) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST EXECUTION SUMMARY");
        System.out.println("=".repeat(60));
        
        // Test counts
        int testsRun = result.getRunCount();
        int testsFailed = result.getFailureCount();
        int testsIgnored = result.getIgnoreCount();
        int testsPassed = testsRun - testsFailed - testsIgnored;
        
        System.out.println("\nTest Counts:");
        System.out.println("  Total Tests Run:    " + testsRun);
        System.out.println("  ✓ Passed:           " + testsPassed);
        System.out.println("  ✗ Failed:           " + testsFailed);
        System.out.println("  ⊘ Ignored:          " + testsIgnored);
        
        // Execution time
        long executionTime = result.getRunTime();
        System.out.println("\nExecution Time:     " + executionTime + " ms");
        
        // Pass rate
        double passRate = (testsRun > 0) ? (double) testsPassed / testsRun * 100 : 0;
        System.out.println("Pass Rate:          " + String.format("%.2f", passRate) + "%");
        
        // Test Case Details
        System.out.println("\n" + "-".repeat(60));
        System.out.println("TEST CASE RESULTS:");
        System.out.println("-".repeat(60));
        
        if (result.wasSuccessful()) {
            System.out.println("\n✓ ALL TESTS PASSED SUCCESSFULLY!");
            System.out.println("\nTest Cases Executed:");
            System.out.println("  ✓ Test Case 1: testOpenHomepage");
            System.out.println("  ✓ Test Case 2: testSearchProduct");
            System.out.println("  ✓ Test Case 3: testFilterSearchResults");
            System.out.println("  ✓ Test Case 4: testVerifyProductDetails");
            System.out.println("  ✓ Test Case 5: testAddProductToCart");
        } else {
            // Print failures
            if (!result.getFailures().isEmpty()) {
                System.out.println("\n✗ FAILED TESTS:");
                System.out.println("-".repeat(60));
                
                for (Failure failure : result.getFailures()) {
                    System.out.println("\n✗ " + failure.getTestHeader());
                    System.out.println("   Reason: " + failure.getMessage());
                    System.out.println("   Trace:");
                    String[] traceLines = failure.getTrace().split("\n");
                    for (String line : traceLines) {
                        if (line.length() > 0) {
                            System.out.println("     " + line);
                        }
                    }
                }
            }
            
            // Print ignored tests
            if (result.getIgnoreCount() > 0) {
                System.out.println("\n⊘ IGNORED TESTS: " + result.getIgnoreCount());
            }
        }
        
        // Final status
        System.out.println("\n" + "=".repeat(60));
        if (result.wasSuccessful()) {
            System.out.println("FINAL STATUS: ✓ SUCCESS");
        } else {
            System.out.println("FINAL STATUS: ✗ FAILED");
        }
        System.out.println("=".repeat(60) + "\n");
        
        // Exit with appropriate code
        System.exit(result.wasSuccessful() ? 0 : 1);
    }
}
