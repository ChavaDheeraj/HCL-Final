package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchResultsPage extends BasePage {

    public SearchResultsPage(
            WebDriver driver) {

        super(driver);
    }

    @FindBy(xpath =
            "/html[1]/body[1]/div[1]/div[1]/div[1]/div[4]/div[3]/div[2]/section[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]")
    WebElement firstProperty;

    public void openFirstProperty()
            throws Exception {

        Thread.sleep(2000);

        scrollToElement(firstProperty);

        jsClick(firstProperty);

        System.out.println(
                "First Property Opened");
    }
}