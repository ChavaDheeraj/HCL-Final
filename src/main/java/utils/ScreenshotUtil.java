package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String testName) {

        TakesScreenshot ts =
                (TakesScreenshot) driver;

        File source =
                ts.getScreenshotAs(
                        OutputType.FILE);

        String destination =
                System.getProperty("user.dir")
                        + "/screenshots/"
                        + testName + ".png";

        File finalDestination =
                new File(destination);

        try {

            FileUtils.copyFile(
                    source,
                    finalDestination);

        } catch (IOException e) {

            e.printStackTrace();
        }

        return destination;
    }
}