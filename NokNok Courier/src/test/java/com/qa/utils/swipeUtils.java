package com.qa.utils;

import com.qa.main.DriverManager;
import io.appium.java_client.AppiumDriver;
import java.net.MalformedURLException;
import java.util.Map;


public class swipeUtils {

    static AppiumDriver driver;

    static {
        try {
            driver = DriverManager.getDriver();
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public swipeUtils() throws MalformedURLException {
    }

    public static void swipeUp(AppiumDriver driver) {
        driver.executeScript("mobile: scrollGesture", Map.of(
                "left", 500,  // X coordinate (adjust if needed)
                "top", 1500,  // Start Y position (bottom area)
                "width", 500, // Scrollable area width
                "height", 2000, // Scrollable area height
                "direction", "up",
                "percent", 1.0 // Scroll amount (1.0 = full screen)
        ));
    }

    public static void swipeDown(AppiumDriver driver) {
        driver.executeScript("mobile: scrollGesture", Map.of(
                "left", 500,
                "top", 500,   // Start Y position (top area)
                "width", 500,
                "height", 1000,
                "direction", "down",
                "percent", 1.0
        ));
    }

}