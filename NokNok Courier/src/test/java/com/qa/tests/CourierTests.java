package com.qa.tests;

import com.qa.main.DriverManager;
import com.qa.utils.WaitUtils;
import com.qa.utils.screenshot;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class CourierTests {



    By activationNextButton = By.id("com.noknok.driver:id/nextButton");
    By proceedButton1 = By.id("android:id/button1");
    By filtersBar = By.id("com.noknok.driver:id/filters");
    By onDutyToggle = By.xpath("//android.widget.TextView[@text='ON DUTY']");
    By offDutyToggle = By.xpath("//android.widget.TextView[@text='OFF DUTY']");
    By map = By.id("com.noknok.driver:id/toggleMapTop");
    By refresh = By.id("om.noknok.driver:id/refresh");
    private AppiumDriver driver;
    private WaitUtils wait;

    @BeforeClass
    public void setup() throws MalformedURLException {
        driver = DriverManager.getDriver();
        wait = new WaitUtils(driver);
        System.out.println(">> Driver and Wait initialized.");
    }

    @Test(priority = 1)
    public void CheckIfTasksAreVisible() {
        try {
            WebElement taskLayout = wait.waitForVisibility(By.id("com.noknok.driver:id/mainContentLayout"));
            Assert.assertTrue(taskLayout.isDisplayed());
            System.out.println(">> Task layout is visible on home screen.");
            WebElement location = wait.waitForVisibility(By.xpath("(//android.widget.TextView[@resource-id=\"com.noknok.driver:id/groupedDeliveryArea\"])[1]"));
            System.out.println(">> Store Location: " + location.getText());

            WebElement order = wait.waitForVisibility(By.id("com.noknok.driver:id/groupedSequenceNumber"));
            System.out.println(">> Order Number: " + order.getText());
            WebElement recipient = wait.waitForVisibility(By.id("com.noknok.driver:id/deliveryRecipient"));
            System.out.println(">> Recipient Name: " + recipient.getText());

        } catch (Exception e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void ClickMapView() {
        try {
            WebElement mapBtn = wait.waitForVisibility(By.id("com.noknok.driver:id/toggleMapTop"));
            mapBtn.click();
            System.out.println(">> Map view clicked.");
            screenshot.takescreenshot(driver);
            Thread.sleep(2000);
            driver.navigate().back();
            System.out.println(">> Back to previous screen.");
        } catch (Exception e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }

    @Test(priority = 3, description = "Verify refresh icon")
    public void verifyRefresh() {
        try {
            Thread.sleep(2000);
            WebElement refreshBtn = wait.waitForVisibility(refresh);
            refreshBtn.click();
            System.out.println("✅ Screen is refreshed.");
        } catch (Exception e) {
            System.out.println("❌ Error in screen refreshing: " + e.getMessage());
        }
    }

    @Test(priority = 4, description = "Verify and switch to ON DUTY if currently OFF DUTY")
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

    @Test(priority = 5)
    public void OpenTaskDetails() {
        try {
            WebElement task = wait.waitForVisibility(By.id("com.noknok.driver:id/mainContentLayout"));
            task.click();
            System.out.println(">> Task clicked.");
            WebElement startBtn = wait.waitForVisibility(By.id("com.noknok.driver:id/tripButton"));
            Assert.assertTrue(startBtn.isDisplayed());
            System.out.println(">> Start Delivery button is visible.");
            screenshot.takescreenshot(driver);
        } catch (Exception e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }
    @Test(priority = 6)
    public void CheckAddressDetails() {
        try {
            WebElement recipient = wait.waitForVisibility(By.id("com.noknok.driver:id/recipientField"));
            System.out.println(">> Recipient Field: " + recipient.getText());

            WebElement address = wait.waitForVisibility(By.id("com.noknok.driver:id/textViewAddress"));
            System.out.println(">> Address Field: " + address.getText());
        } catch (Exception e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }

    @Test(priority = 7)
    public void TakeBuildingPicture() {
        try {
            WebElement takePicBtn = wait.waitForVisibility(By.id("com.noknok.driver:id/imageBuilding"));
            takePicBtn.click();
            System.out.println(">> Opened camera screen.");
            WebElement capture = wait.waitForVisibility(By.id("com.noknok.driver:id/image"));
            capture.click();
            System.out.println(">> Clicked capture image.");
            WebElement shutter = wait.waitForVisibility(By.id("com.transsion.camera:id/shutter_button"));
            shutter.click();
            System.out.println(">> Shutter clicked.");
            screenshot.takescreenshot(driver);
            WebElement done = wait.waitForVisibility(By.id("com.transsion.camera:id/done_button"));
            done.click();
            System.out.println(">> Done with camera.");
            WebElement submit = wait.waitForVisibility(By.id("com.noknok.driver:id/submit"));
            submit.click();
            System.out.println(">> Submit button clicked.");

        } catch (Exception e) {
            System.out.println(">> Error while taking picture: " + e.getMessage());
        }
    }

    @Test(priority = 8)
    public void CheckExchangeRateVisibility() {
        try {
            // You can add visibility check here if the exchange rate element exists.
            System.out.println(">> Exchange rate check is pending implementation.");
        } catch (Exception e) {
            System.out.println(">> Error: " + e.getMessage());
        }
    }
}
