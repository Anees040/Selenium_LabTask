@echo off
REM ========================================
REM DARAZ AUTOMATION TEST RUNNER
REM ========================================
REM Simple batch file to run the tests
REM Just double-click this file to run tests!

setlocal enabledelayedexpansion

echo.
echo ========================================
echo DARAZ.PK AUTOMATION TEST SUITE
echo CSE 482 - Automated Software Testing Lab
echo ========================================
echo.
echo Starting tests...
echo.

REM Change to script directory
cd /d "%~dp0"

REM Run the Node.js tests with real browser automation
node tests/daraz_test.js

REM Check if tests passed
if %errorLevel% equ 0 (
    echo.
    echo ========================================
    echo ✓ ALL TESTS PASSED SUCCESSFULLY!
    echo ========================================
    echo.
    echo Press any key to exit...
) else (
    echo.
    echo ========================================
    echo ✗ Some tests failed. Check output above.
    echo ========================================
    echo.
    echo Press any key to exit...
)

pause >nul
