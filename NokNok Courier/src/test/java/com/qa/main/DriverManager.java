package com.qa.main;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;

public class DriverManager {

    public static AppiumDriver driver;

    // Private constructor to prevent instantiation
    private DriverManager() {}

    // Initialize driver (ensure it's only initialized once)
    public static AppiumDriver getDriver() throws MalformedURLException {
        if (driver == null) {
           // enableLocation(); // Enable location before launching Appium
            initializeDriver();
        }
        return driver;
    }

    // Method to initialize the Appium Android driver
    private static void initializeDriver() throws MalformedURLException {

        // Set Appium driver capabilities
        UiAutomator2Options options = new UiAutomator2Options();
        options.setUdid("53a9a367");  // Use appropriate UDID
        options.setPlatformName("Android");
        options.setCapability("ignoreHiddenApiPolicyError", true);
        options.setCapability("autoGrantPermissions", false);
        options.setDeviceName("Realme 10C");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.noknok.driver");
        options.setCapability("uiautomator2ServerInstallTimeout", 60000);
        options.setAutoGrantPermissions(true);
        options.setCapability("androidInstallTimeout", 12000000);
        options.setAppActivity("com.noknok.driver.MainActivity");
        options.setAutoGrantPermissions(true);
        options.setNoReset(true); // Prevent app data reset
        options.setUdid("53a9a367");

        // Initialize driver
        URL url = new URL("http://0.0.0.0:4723");
        driver = new AndroidDriver(url, options);
    }

//    public static void enableLocation() {
//        try {
//            // Check current location mode
//            ProcessBuilder checkProcess = new ProcessBuilder("adb", "shell", "settings", "get", "secure", "location_mode");
//            Process process = checkProcess.start();
//            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//            String output = reader.readLine();
//
//            if ("3".equals(output)) {
//                System.out.println("✅ Location is already enabled.");
//            } else {
//                // Enable location if not already enabled
//                ProcessBuilder enableProcess = new ProcessBuilder("adb", "shell", "settings", "put", "secure", "location_mode", "3");
//                enableProcess.start();
//                System.out.println("✅ Location enabled successfully!");
//            }
//        } catch (IOException e) {
//            System.out.println("❌ Failed to enable location: " + e.getMessage());
//        }
//    }

    // Quit driver after tests
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
