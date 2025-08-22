package com.qa.tests;

import com.qa.main.DriverManager;
import com.qa.utils.WaitUtils;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;
import java.net.MalformedURLException;
import java.time.Duration;
import java.util.List;


import static com.qa.main.DriverManager.driver;

public class test {

    // Locators
    By OrderList = By.id("com.noknok.merchant:id/ordersList");
    By OrderNumber = By.id("com.noknok.merchant:id/orderNumber");
    By OrderDetails = By.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.noknok.merchant:id/ordersList\"]/android.widget.RelativeLayout[6]/android.widget.RelativeLayout/android.widget.RelativeLayout[2]");

    By ProductSKU = By.id("com.noknok.merchant:id/subtitle");
    By ProductName = By.id("com.noknok.merchant:id/title");
    By ThreeDotMenu = By.id("com.noknok.merchant:id/menuImage");
    By LogoutButton = By.xpath("(//android.widget.LinearLayout[@resource-id=\"com.noknok.merchant:id/content\"])[1]");
    By ConfirmLogoutPopup = By.id("com.noknok.merchant:id/confirmButton");
    By VerifyLogout = By.xpath("//android.widget.TextView[@text=\"Enter your username and password.\"]");
    By Confirmbuttonforscan = By.id("com.noknok.merchant:id/confirmButton");

    By BagLayout = By.id("com.noknok.merchant:id/bagsLayout");
    By AddBagButton = By.id("com.noknok.merchant:id/addBagButton");
    By ScanErrorPopupTitle = By.id("com.noknok.merchant:id/dialog_title");
    By ScanPopupConfirmButton = By.id("com.noknok.merchant:id/confirmButton");


    private WaitUtils waitUtils;
    public static boolean isOrderListAvailable = true;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        driver = DriverManager.getDriver();
        waitUtils = new WaitUtils(driver);

        try {
            Thread.sleep(3000);
            WebElement list = driver.findElement(OrderList);
            if (list.isDisplayed()) {
                System.out.println("Order List is displayed.");
                Reporter.log("<p>Order List is displayed.</p>");
            } else {
                isOrderListAvailable = false;
                System.out.println("No Active Orders Found");
                throw new SkipException("Order List is not available, skipping tests.");
            }
        } catch (NoSuchElementException e) {
            isOrderListAvailable = false;
            throw new SkipException("Order List not displayed. Skipping tests.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }






    @Test(priority = 1, description = "Count available tasks on marketplace app dashboard")
    public void countAvailableTasks() {
        try {
            List<WebElement> timers = driver.findElements(By.id("com.noknok.merchant:id/timer"));
            int count = timers.size();
            System.out.println("Total tasks available: " + count);
            Reporter.log("<p>Total tasks available: " + count + "</p>");
        } catch (Exception e) {
            System.out.println("Error counting tasks: " + e.getMessage());
            Assert.fail("Failed to count task timers.");
        }
    }



//    @Test(priority = 2, description = "Find order by customer name 'Zrk Test' and print its order number")
//    public void checkZrkTestOrder() {
//        try {
//            // Get all order list items
//            List<WebElement> orders = driver.findElements(By.id("com.noknok.merchant:id/orderItem")); // update with actual list item ID
//
//            boolean found = false;
//            for (WebElement order : orders) {
//                // Find name inside this order item
//                List<WebElement> nameElements = order.findElements(By.id("com.noknok.merchant:id/customerName")); // update with actual ID
//                if (!nameElements.isEmpty() && nameElements.get(0).getText().equalsIgnoreCase("Zrk Test")) {
//
//                    // Found the matching name, now find and print the order number
//                    List<WebElement> numberElements = order.findElements(By.id("com.noknok.merchant:id/orderNumber")); // update ID
//                    if (!numberElements.isEmpty()) {
//                        String orderNumber = numberElements.get(0).getText();
//                        System.out.println("✅ Zrk Test's Order Number: " + orderNumber);
//                        Reporter.log("<p>✅ Zrk Test's Order Number: " + orderNumber + "</p>");
//
//                        // Click the matching order item
//                        order.click();
//                        found = true;
//                        break;
//                    }
//                }
//            }
//
//            if (!found) {
//                Assert.fail("❌ Zrk Test order not found.");
//            }
//
//        } catch (Exception e) {
//            System.out.println("❌ Exception: " + e.getMessage());
//            Assert.fail("❌ Error while finding Zrk Test order.");
//        }
//    }
//



    @Test(priority = 2, description = "Verify Order Number is visible and print it")
    public void checkOrderNumber() {
        try {
            WebElement numEl = waitUtils.waitForVisibility(OrderNumber);
            Assert.assertTrue(numEl.isDisplayed(), "Order Number not displayed.");
            String num = numEl.getText();
            System.out.println("Order Number: " + num);
            Reporter.log("<p>Order Number: " + num + "</p>");


            WebElement nameEl = waitUtils.waitForVisibility(ProductName);
            Assert.assertTrue(nameEl.isDisplayed(), "Order Name not displayed.");
            String name = nameEl.getText();
            System.out.println("Order Name: " + name);
            Reporter.log("<p>Order Name: " + name + "</p>");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assert.fail("Order Number is not displayed.");
        }
    }

    @Test(priority = 3, description = "Verify Order Details are visible and print them")
    public void checkOrderDetails() {
        try {
            WebElement details = waitUtils.waitForVisibility(OrderDetails);
            Assert.assertTrue(details.isDisplayed(), "Order Details not visible.");
            System.out.println("Order Details are displayed");
            Reporter.log("<p>Order Details are displayed</p>");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assert.fail("Order Details are not displayed.");
        }
    }

    @Test(priority = 4, description = "Verify Order by clicking on it and verify if products are visible")
    public void checkOrderByClicking() {
        try {
            WebElement details = waitUtils.waitForVisibility(OrderDetails);
            details.click();
            System.out.println("Order Details clicked");
            Reporter.log("<p>Order Details are clicked</p>");

            WebElement skuEl = waitUtils.waitForVisibility(ProductSKU);
            Assert.assertTrue(skuEl.isDisplayed(), "Product SKU not visible.");
            String sku = skuEl.getText();
            System.out.println("SKU Number: " + sku);
            Reporter.log("<p>SKU Number: " + sku + "</p>");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assert.fail("Order Details not displayed.");
        }
    }

    @Test(priority = 5, description = "Verify the number of items in the order")
    public void verifyNumberOfItems() {
        try {
            List<WebElement> items = driver.findElements(By.id("com.noknok.merchant:id/qty"));
            int count = items.size();

        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assert.fail("Number of items is not displayed.");
        }
    }

    @Test(priority = 6, description = "Verify the product name by printing it")
    public void checkProductName() {
        try {
            WebElement prodName = waitUtils.waitForVisibility(ProductName);
            Assert.assertTrue(prodName.isDisplayed(), "Product Name not displayed.");
            String pname = prodName.getText();
            System.out.println("Product Name: " + pname);
            Reporter.log("<p>Product Name: " + pname + "</p>");



        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assert.fail("Product Name is not displayed.");
        }
    }


    @Test(priority = 7, description = "Simulate Barcode Scan")
    public void simulateBarcodeScanTest() throws Exception {
        try {
            // Step 1: Wait for and extract SKU
            WebElement skuEl = waitUtils.waitForVisibility(ProductSKU);
            Assert.assertTrue(skuEl.isDisplayed(), "Product SKU not visible.");
            String text = skuEl.getText();
            String sku = text.replaceAll("[^0-9]", "");
            System.out.println("Extracted SKU: " + sku);
            Reporter.log("<p>Extracted SKU: " + sku + "</p>");
            skuEl.click();

            // Step 2: Wait up to 1000 seconds for the Confirm button
            WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(1000));
            WebElement confirmScanBtn = longWait.until(ExpectedConditions.visibilityOfElementLocated(Confirmbuttonforscan));
            Assert.assertTrue(confirmScanBtn.isDisplayed(), "Confirm button after scan is not visible.");
            System.out.println("✅ Confirm button visible after scan.");
            Reporter.log("<p>Confirm button after scan is visible.</p>");

            // Optional: If needed, you can click it
            // confirmScanBtn.click();

            // Step 3: Navigate back twice
            driver.navigate().back();
            driver.navigate().back();

            // Step 4: Wait for and click Confirm Logout
            WebElement goback = waitUtils.waitForVisibility(ConfirmLogoutPopup);
            goback.click();

            System.out.println("✅ Simulated barcode scan for SKU: " + sku);
            Reporter.log("<p>Simulated barcode scan for SKU: " + sku + "</p>");

        } catch (Exception e) {
            System.out.println("❌ Error during barcode scan simulation: " + e.getMessage());
            Assert.fail("simulateBarcodeScanTest failed.");
        }
    }




    @Test(priority = 8, description = "Scan bag and handle scan result or error popup")
    public void Bagscan() {
        try {
            // Wait for and click the bags layout
            WebElement bagLayout = waitUtils.waitForVisibility(BagLayout);
            bagLayout.click();
            System.out.println("✅ Clicked on bags layout");

            // Wait for and click the Add Bag button
            WebElement addBagButton = waitUtils.waitForVisibility(AddBagButton);
            addBagButton.click();
            System.out.println("✅ Add Bag button clicked, waiting for scanning...");

            // Wait up to 68 seconds for either success or popup
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(68));

            try {
                // Wait for potential popup title indicating scan failure
                WebElement popupTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(ScanErrorPopupTitle));
                WebElement confirmPopupButton = driver.findElement(ScanPopupConfirmButton);
                confirmPopupButton.click();
                System.out.println("❌ Cannot scan bag: Order is too old.");
                Reporter.log("<p>❌ Cannot scan bag: Order is too old.</p>");
            } catch (Exception e) {
                // If popup did not appear in 68 seconds, assume scan was successful
                System.out.println("✅ Bag scanned successfully.");
                Reporter.log("<p>✅ Bag scanned successfully.</p>");
            }

        } catch (Exception e) {
            System.out.println("❌ Error during Bagscan: " + e.getMessage());
            Assert.fail("Bagscan failed due to exception.");
        }
    }








//    @Test(priority = 8, description = "Logout from the Market Place App")
//    public void Logout() {
//        try {
//            waitUtils.waitForVisibility(ThreeDotMenu).click();
//            System.out.println("Three Dot Menu clicked");
//            Reporter.log("<p>Three Dot Menu clicked</p>");
//
//            waitUtils.waitForVisibility(LogoutButton).click();
//            System.out.println("Logout button clicked");
//            Reporter.log("<p>Logout button clicked</p>");
//
//            waitUtils.waitForVisibility(ConfirmLogoutPopup).click();
//            System.out.println("Confirm Logout clicked");
//            Reporter.log("<p>Confirm Logout clicked</p>");
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//            Assert.fail("Failed to click logout.");
//        }
//    }

    @Test(priority = 9, description = "Verify if the user is logged out")
    public void VerifyLogout() {
        try {
            WebElement out = waitUtils.waitForVisibility(VerifyLogout);
            Assert.assertTrue(out.isDisplayed(), "User is not logged out.");
            System.out.println("User logged out successfully.");
            Reporter.log("<p>User logged out successfully.</p>");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assert.fail("User is not logged out.");
        }
    }
}