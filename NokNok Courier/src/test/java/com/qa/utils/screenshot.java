package com.qa.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.NoSuchElementException;
import org.testng.Reporter;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Base64;

public class screenshot{

    static final int DESIRED_WIDTH = 300;
    static final int DESIRED_HEIGHT = 600;
    public static void takescreenshot(AppiumDriver driver) {

        String screenshotBase64 = "";
        try {
            File screenshotFile = driver.getScreenshotAs(OutputType.FILE);
            BufferedImage screenshotImage = ImageIO.read(screenshotFile);

            // Compress the screenshot image
            BufferedImage compressedImage = compressImage(screenshotImage);

            // Convert the compressed image to Base64
            screenshotBase64 = imageToBase64(compressedImage);

        } catch (IOException | NoSuchElementException | TimeoutException ex) {
            ex.printStackTrace();
        }

        Reporter.log("<p><img src=\"data:image/png;base64," + screenshotBase64 + "\" alt=\"Screenshot\" width=\"" + DESIRED_WIDTH + "\" height=\"" + DESIRED_HEIGHT + "\" ></p>");
    }

    private static BufferedImage compressImage(BufferedImage image) {
        // Create a new buffered image with the desired width and height
        BufferedImage resizedImage = new BufferedImage(DESIRED_WIDTH, DESIRED_HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = resizedImage.createGraphics();
        graphics.drawImage(image, 0, 0, DESIRED_WIDTH, DESIRED_HEIGHT, null);
        graphics.dispose();
        return resizedImage;
    }

    private static String imageToBase64(BufferedImage image) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
            // Write the image to the output stream
            ImageIO.write(image, "png", outputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
        // Convert the output stream to a Base64 string
        return Base64.getEncoder().encodeToString(outputStream.toByteArray());
    }


}



