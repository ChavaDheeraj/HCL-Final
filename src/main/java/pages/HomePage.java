package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {

        super(driver);
    }

    @FindBy(id = "cookie_set_popup_ok")
    WebElement cookiePopup;

    @FindBy(id = "inPageSearchForm_0")
    WebElement buyButton;

    @FindBy(xpath =
            "//div[contains(text(),'All Residential')]")
    WebElement allResidential;

    @FindBy(id = "keyword2")
    WebElement searchBox;

    @FindBy(id = "searchform_search_btn")
    WebElement searchButton;

    public void handleCookiePopup() {

        try {

            Thread.sleep(1000);

            jsClick(cookiePopup);

        } catch (Exception e) {

            System.out.println(
                    "No Cookie Popup");
        }
    }

    public void clickBuy() throws Exception {

        Thread.sleep(1000);

        jsClick(buyButton);

        System.out.println(
                "Buy Clicked");
    }

    public void selectResidentialType()
            throws Exception {

        Thread.sleep(1000);

        jsClick(allResidential);

        Thread.sleep(1000);

        WebElement clearButton =
                driver.findElement(
                        By.xpath(
                        "//span[contains(text(),'Clear')]"));

        jsClick(clearButton);

        Thread.sleep(500);

        WebElement checkbox1 =
                driver.findElement(
                        By.xpath(
                        "//label[@for='1']"));

        jsClick(checkbox1);

        Thread.sleep(500);

        WebElement checkbox2 =
                driver.findElement(
                        By.xpath(
                        "//label[@for='2']"));

        jsClick(checkbox2);

        Thread.sleep(500);

        WebElement checkbox90 =
                driver.findElement(
                        By.xpath(
                        "//label[@for='90']"));

        jsClick(checkbox90);

        System.out.println(
                "Residential Types Selected");
    }

    public void searchCity(String city)
            throws Exception {

        Thread.sleep(1000);

        jsClick(searchBox);

        searchBox.clear();

        searchBox.sendKeys(city);

        System.out.println(
                "City Entered");

        Thread.sleep(1500);

        searchBox.sendKeys(
                Keys.ARROW_DOWN);

        searchBox.sendKeys(
                Keys.ENTER);

        System.out.println(
                "Suggestion Selected");
    }

    public void clickSearch()
            throws Exception {

        Thread.sleep(1000);

        jsClick(searchButton);

        System.out.println(
                "Search Clicked");
    }
}