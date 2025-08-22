package com.qa.tests;

import com.qa.main.DriverManager;
import com.qa.utils.WaitUtils;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.time.Duration;

public class LoginTests {

    // Element locators
    By countryCode = By.id("com.noknok.driver:id/countryCodeButton");
    By searchBarCode = By.id("com.noknok.driver:id/editTextSearchCountryCode");
    By pakistanOption = By.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id='com.noknok.driver:id/recyclerViewCountryCodes']/android.widget.LinearLayout");
    By phoneNumberField = By.id("com.noknok.driver:id/phoneNumberField");
    By nextButton = By.id("com.noknok.driver:id/verifyPhoneNumberButton");
    By activationNextButton = By.id("com.noknok.driver:id/nextButton");
    By proceedButton1 = By.id("android:id/button1");
    By filtersBar = By.id("com.noknok.driver:id/filters");
    By onDutyToggle = By.xpath("//android.widget.TextView[@text='ON DUTY']");
    By offDutyToggle = By.xpath("//android.widget.TextView[@text='OFF DUTY']");
    By map = By.id("com.noknok.driver:id/toggleMapTop");
    By refresh = By.id("om.noknok.driver:id/refresh");

    AppiumDriver driver;
    WaitUtils wait;

    @BeforeClass
    public void setup() throws MalformedURLException {
        driver = DriverManager.getDriver();
        wait = new WaitUtils(driver);

        // ✅ Set global implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("✅ Appium Driver and WaitUtils initialized with implicit wait.");
    }

    @Test(priority = 1)
    public void selectPakistanCode() {
        try {
            WebElement countryCodeBtn = wait.waitForVisibility(countryCode);
            countryCodeBtn.click();
            System.out.println("✅ Clicked on country code dropdown.");

            WebElement searchInput = wait.waitForVisibility(searchBarCode);
            searchInput.sendKeys("Pakistan");
            System.out.println("✅ Typed 'Pakistan' in the search bar.");

            WebElement pakistan = wait.waitForVisibility(pakistanOption);
            pakistan.click();
            System.out.println("✅ Selected Pakistan country code.");
        } catch (Exception e) {
            System.out.println("❌ Error in selectPakistanCode: " + e.getMessage());
        }
    }

//    @Test(priority = 2)
//    public void enterInvalidPhoneNumber() {
//        try {
//            WebElement phoneInput = wait.waitForVisibility(phoneNumberField);
//            phoneInput.sendKeys("3329390685");
//            System.out.println("✅ Entered invalid phone number.");
//
//            WebElement nextBtn = wait.waitForVisibility(nextButton);
//            nextBtn.click();
//            System.out.println("✅ Clicked on 'Next' button.");
//
//            WebElement proceedBtn = wait.waitForVisibility(proceedButton1);
//            Thread.sleep(5000); // simulate wait for activation code
//            proceedBtn.click();
//            System.out.println("Click on proceed button for invalid phone number");
//
//            // Wait briefly for toast to appear
//            Thread.sleep(2000);
//
//            // Capture toast message
//            WebElement toastMessage = driver.findElement(By.xpath("//android.widget.Toast[1]"));
//            String toastText = toastMessage.getText();
//
//            System.out.println("🔔 Toast message appeared: " + toastText);
//
//            if (toastText.contains("Phone Number is not registered")) {
//                System.out.println("⚠️ Number not registered. You may re-edit the phone field.");
//                // You can now clear or reset the phone input if needed:
//                phoneInput.clear();
//            }
//
//        } catch (Exception e) {
//            System.out.println("❌ Error in enterInvalidPhoneNumber: " + e.getMessage());
//        }
//
//    }

    @Test(priority = 3)
    public void handleWrongPhoneNumberDialog() {
        try {
            WebElement alertMessage = driver.findElement(By.id("android:id/message"));
            String messageText = alertMessage.getText();
            System.out.println("⚠️ Alert message shown: " + messageText);

            System.out.println("❗ We are trying to proceed with a wrong phone number.");
            System.out.println("🚫 We will cancel for now.");

            WebElement cancelButton = driver.findElement(By.id("android:id/button2"));
            cancelButton.click();
            System.out.println("✅ Cancel button clicked.");
        } catch (Exception e) {
            System.out.println("❌ Error handling wrong phone number dialog: " + e.getMessage());
        }
    }
    @Test(priority = 4)
    public void enterValidPhoneNumber() {
        try {
            WebElement phoneInput = wait.waitForVisibility(phoneNumberField);
            phoneInput.sendKeys("3082982668");
            System.out.println("✅ Entered valid phone number.");
            WebElement nextBtn = wait.waitForVisibility(nextButton);
            nextBtn.click();
            System.out.println("✅ Clicked on 'Next' button.");
            Thread.sleep(3000);
            WebElement proceedBtn = wait.waitForVisibility(proceedButton1);
            Thread.sleep(5000); // simulate wait for activation code
            proceedBtn.click();
            Thread.sleep(10000);
            System.out.println("✅ Clicked on 'Proceed' after activation code.");
        } catch (Exception e) {
            System.out.println("❌ Error in enterValidPhoneNumber: " + e.getMessage());
        }
    }

    @Test(priority = 5)
    public void enterActivationCode() {
        try {
            try {
                // Wait for activation code field
                WebElement codeField = wait.waitForVisibility(By.id("com.noknok.driver:id/activationCodeField"));
                System.out.println("✅ Activation code field is visible.");
                Thread.sleep(6000);
                // Check if field is empty
                String codeValue = codeField.getText().trim();
                if (codeValue.isEmpty()) {
                    System.out.println("⏳ Activation code field is empty. Waiting for 4 seconds...");
                    Thread.sleep(4000);
                    codeValue = codeField.getText().trim(); // Re-check after wait
                }

                if (!codeValue.isEmpty()) {
                    // Field is now filled, proceed to click Next
                    Thread.sleep(4000);
                    WebElement nextBtn = wait.waitForVisibility(By.id("com.noknok.driver:id/nextButton"));
                    nextBtn.click();
                    System.out.println("✅ Activation code filled. Clicked on 'Next' button.");
                } else {
                    System.out.println("❌ Activation code is still empty after wait. Aborting next click.");
                }

            } catch (Exception e) {
                System.out.println("❌ Error in waiting for activation code input: " + e.getMessage());
            }

        } catch (Exception e) {
            try {
                // If OTP screen fails, check if it's actually the master code screen
                WebElement masterCodeTitle = wait.waitForVisibility(By.id("com.noknok.driver:id/verifyYourNumberTv"));
                if (masterCodeTitle.isDisplayed()) {
                    WebElement codeField = wait.waitForVisibility(By.id("com.noknok.driver:id/activationCodeField"));
                    codeField.sendKeys("2510");
                    System.out.println("✅ Entered master code: 2510");

                    WebElement nextBtn = wait.waitForVisibility(By.id("com.noknok.driver:id/nextButton"));
                    Thread.sleep(2000);
                    nextBtn.click();
                    System.out.println("✅ Clicked on 'Next' after master code.");
                    Thread.sleep(5000);

                    WebElement filters = wait.waitForVisibility(filtersBar);
                    Assert.assertTrue(filters.isDisplayed(), "❌ Filters bar not displayed.");
                    System.out.println("✅ Login success, filters bar is visible.");
                }
            } catch (Exception ex) {
                System.out.println("❌ Error during master code login flow: " + ex.getMessage());
            }
        }
    }

    @Test(priority = 6, description = "Verify map option")
    public void verifyMap() {
        try {
            Thread.sleep(6000);
            WebElement Openmap = wait.waitForVisibility(map);
            Openmap.click();
            System.out.println("✅ Map is opened for driver.");

            WebElement proceedBtn = wait.waitForVisibility(proceedButton1);
            Thread.sleep(5000);
            proceedBtn.click();
            System.out.println("✅ Clicked on 'Proceed' after activation code.");
        } catch (Exception e) {
            System.out.println("❌ Error in map: " + e.getMessage());
        }
    }

    @Test(priority = 6, description = "Verify refresh icon")
    public void verifyRefresh() {
        try {
            WebElement refreshBtn = wait.waitForVisibility(refresh);
            refreshBtn.click();
            System.out.println("✅ Screen is refreshed.");
        } catch (Exception e) {
            System.out.println("❌ Error in screen refreshing: " + e.getMessage());
        }
    }

    @Test(priority = 7, description = "Verify and switch to ON DUTY if currently OFF DUTY")
    public void verifyAndToggleDutyStatus() {
        try {
            WebElement offDutyElement = wait.waitForVisibility(offDutyToggle);
            if (offDutyElement.isDisplayed()) {
                System.out.println("🚨 Currently in OFF DUTY mode.");
                Thread.sleep(2000);
                offDutyElement.click();
                System.out.println("✅ Clicked to switch from OFF DUTY to ON DUTY.");
            } else {
                System.out.println("✅ Already in ON DUTY mode.");
            }

            Thread.sleep(3000); // wait for toggle effect
            WebElement onDutyElement = wait.waitForVisibility(onDutyToggle);
            Assert.assertTrue(onDutyElement.isDisplayed(), "❌ ON DUTY toggle is not displayed.");
            System.out.println("✅ Confirmed ON DUTY mode is active.");
        } catch (Exception e) {
            System.out.println("❌ Error during duty toggle check: " + e.getMessage());
        }
    }

    // ✅ Helper method to capture toast messages
    public void captureToastMessage() {
        try {
            String toast = driver.findElement(By.xpath("//android.widget.Toast[1]")).getDomAttribute("name");
            System.out.println("📢 Toast Message: " + toast);
        } catch (Exception e) {
            System.out.println("❌ Error capturing toast: " + e.getMessage());
        }
    }
}
