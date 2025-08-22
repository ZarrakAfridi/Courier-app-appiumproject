package com.qa.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

import java.time.Duration;

public class WaitUtils {

    private AppiumDriver driver;
    private final WebDriverWait wait;

    // Constructor that correctly initializes the driver
    public WaitUtils(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    // Method to wait for visibility of an element
    public WebElement waitForVisibility(By elementLocator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));
    }

    // Method to wait for an element to be clickable
    public WebElement waitForElementToBeClickable(By elementLocator) {
        return wait.until(ExpectedConditions.elementToBeClickable(elementLocator));
    }

    // Method to wait for an element to be present
    public WebElement waitForElementPresence(By elementLocator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(elementLocator));
    }

    public static void verifyToastMessage(AppiumDriver driver, String expectedMessage) {
        try {
            // Locate the toast message
            WebElement toastElement = driver.findElement(By.xpath("//android.widget.Toast[1]"));
            String actualToastMsg = toastElement.getDomAttribute("name");

            // Print and log the toast message
            System.out.println("Got the Toast Message: " + actualToastMsg);
            Reporter.log("<p>Got the Toast Message: " + actualToastMsg + "</p>");

            // Assert that the toast message is not empty
            Assert.assertNotNull(actualToastMsg, "Toast message was not displayed.");

            // Take a screenshot for verification
            screenshot.takescreenshot(driver);

            // Assert if the actual toast message matches the expected message
            Assert.assertTrue(actualToastMsg.contains(expectedMessage),
                    "Toast message did not match the expected message. Expected: [" + expectedMessage + "] but got: [" + actualToastMsg + "]");

        } catch (Exception e) {
            System.out.println("Failed to capture toast message: " + e.getMessage());
            Reporter.log("<p style='color:red;'>Failed to capture toast message: " + e.getMessage() + "</p>");
            Assert.fail("Could not find toast message.");
        }
    }

    public boolean waitForInvisibility(By verifyAddedCard) {
        try {
            // Wait for the element to be invisible
            wait.until(ExpectedConditions.invisibilityOfElementLocated(verifyAddedCard));
            return true;
        } catch (Exception e) {
            System.out.println("Element is still visible: " + e.getMessage());
            Reporter.log("<p style='color:red;'>Element is still visible: " + e.getMessage() + "</p>");
            return false;
        }

    }

}
