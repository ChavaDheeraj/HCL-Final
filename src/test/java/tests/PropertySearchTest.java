package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.PropertyDetailsPage;
import pages.SearchResultsPage;

public class PropertySearchTest
        extends BaseTest {

    @Test
    public void propertySearchTest()
            throws Exception {

        HomePage home =
                new HomePage(driver);

        home.handleCookiePopup();

        home.clickBuy();

        home.selectResidentialType();

        home.searchCity("Hyderabad");

        home.clickSearch();

        SearchResultsPage results =
                new SearchResultsPage(driver);

        results.openFirstProperty();

        Thread.sleep(3000);

        for(String window :
                driver.getWindowHandles()) {

            driver.switchTo()
                    .window(window);
        }

        System.out.println(
                "Switched To New Tab");

        PropertyDetailsPage details =
                new PropertyDetailsPage(driver);

        details.validatePropertyDetails();

        System.out.println(
                "Property Validation Successful");
    }
}