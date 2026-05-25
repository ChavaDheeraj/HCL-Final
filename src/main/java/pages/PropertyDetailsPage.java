package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PropertyDetailsPage
        extends BasePage {

    public PropertyDetailsPage(
            WebDriver driver) {

        super(driver);
    }

    @FindBy(tagName = "h1")
    WebElement propertyTitle;

    @FindBy(xpath =
            "//*[contains(text(),'₹')]")
    WebElement propertyPrice;

    @FindBy(xpath =
            "//*[contains(@class,'address')]")
    WebElement propertyLocation;

    public void validatePropertyDetails()
            throws Exception {

        Thread.sleep(3000);

        System.out.println(
                "Title Displayed : "
                        + propertyTitle.isDisplayed());

        System.out.println(
                "Price Displayed : "
                        + propertyPrice.isDisplayed());

        System.out.println(
                "Location Displayed : "
                        + propertyLocation.isDisplayed());
    }
}