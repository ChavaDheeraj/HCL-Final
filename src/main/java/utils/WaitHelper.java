package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitHelper {

    WebDriver driver;

    public WaitHelper(WebDriver driver) {

        this.driver = driver;
    }

    public void waitForVisibility(
            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions
                        .visibilityOf(element));
    }
    
    public void waitForClickable(
            WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(element));
    }
}