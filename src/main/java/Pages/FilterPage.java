package Pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FilterPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;


    public FilterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;

        PageFactory.initElements(driver, this);  
    }

   

    @FindBy(xpath = "//button[.//span[text()='Destinations']]")
    WebElement destinationBtn;

    @FindBy(xpath = "//button[contains(@data-testid,'destination-pill-button') and not(@disabled)]")
    List<WebElement> destinationOptions;

    @FindBy(xpath = "//span[contains(text(),'Departure Port')]")
    WebElement departureBtn;

    @FindBy(xpath = "//button[contains(@data-testid,'departurePort-pill-button') and not(@disabled)]")
    List<WebElement> departureOptions;

    @FindBy(xpath = "//button[.//span[text()='Number of nights']]")
    WebElement nightsBtn;

    @FindBy(xpath = "//button[contains(@data-testid,'nights-pill-button') and not(@disabled)]")
    List<WebElement> nightOptions;

    @FindBy(xpath = "//span[contains(text(),'Cruise dates')]")
    WebElement cruiseDatesBtn;

    @FindBy(xpath = "//button[@data-testid='month-pill-button' and not(@disabled)]")
    List<WebElement> monthOptions;

    @FindBy(xpath = "//button[@data-testid='search-all-selected-filters-button']")
    WebElement applyFilterBtn;

    @FindBy(xpath = "//button[normalize-space()='Apply']")
    WebElement applyDepartureBtn;

    @FindBy(xpath = "//div[@data-testid='sort-by-results-dropdown']//button")
    WebElement sortBtn;

    @FindBy(xpath = "//div[@data-testid='sort-by-results-dropdown']//li//p")
    List<WebElement> sortOptions;

    @FindBy(xpath = "(//div[@data-testid='number-results-label']//span)[2]")
    WebElement resultText;


    public String selectDestination() {

        wait.until(ExpectedConditions.elementToBeClickable(destinationBtn));
        js.executeScript("arguments[0].click();", destinationBtn);

        wait.until(ExpectedConditions.visibilityOfAllElements(destinationOptions));

        String dest = "";

        for (WebElement region : destinationOptions) {

            js.executeScript("arguments[0].scrollIntoView(true);", region);

            if (region.isDisplayed() && region.isEnabled()) {

                region.click();
                dest = region.getText();

                System.out.println("Selected destination: " + dest);
                break;
            }
        }

        js.executeScript("arguments[0].click();", applyFilterBtn);

        return dest;
    }

    public String selectDeparture() {

        wait.until(ExpectedConditions.elementToBeClickable(departureBtn));
        js.executeScript("arguments[0].click();", departureBtn);

        wait.until(ExpectedConditions.visibilityOfAllElements(departureOptions));

        String dep = "";

        for (WebElement port : departureOptions) {

            js.executeScript("arguments[0].scrollIntoView(true);", port);

            if (port.isDisplayed() && port.isEnabled()) {

                port.click();
                dep = port.getText();

                System.out.println("Selected port: " + dep);
                break;
            }
        }

        js.executeScript("arguments[0].click();", applyDepartureBtn);

        return dep;
    }

    public String selectNumberOfNights() {
        wait.until(ExpectedConditions.elementToBeClickable(nightsBtn));
        js.executeScript("arguments[0].click();", nightsBtn);

        wait.until(ExpectedConditions.visibilityOfAllElements(nightOptions));
        boolean found=false;
        String value = "";

        for (WebElement night : nightOptions) {

            js.executeScript("arguments[0].scrollIntoView(true);", night);

            if (night.isDisplayed() && night.isEnabled()) {

                String text = night.getText();

                js.executeScript("arguments[0].click();", night);
                found=true;

                value = text.replace(" Nights", "").trim();

                System.out.println("Night selected: " + value);
                break;
            }
        }
        if (!found) {
            System.out.println("No nights available");
        }


        js.executeScript("arguments[0].click();", applyFilterBtn);

        return value;
    }

    public List<String> selectMonths() {

        boolean monthSelected = false;
        List<String> selectedMonths = new ArrayList<>();

        wait.until(ExpectedConditions.elementToBeClickable(cruiseDatesBtn));
        js.executeScript("arguments[0].click();", cruiseDatesBtn);

       
        wait.until(driver -> monthOptions.size() >= 0);

       
        if (monthOptions.size() > 0) {

            for (WebElement month : monthOptions) {

                if (selectedMonths.size() == 4) break;

                if (month.isDisplayed() && month.isEnabled()) {

                    String value = month.getText();

                    if (!selectedMonths.contains(value)) {

                        js.executeScript("arguments[0].click();", month);

                        System.out.println("Selected month: " + value);

                        selectedMonths.add(value);

                        monthSelected = true;
                    }
                }
            }

        } else {
            System.out.println("No months available");
        }

       
        js.executeScript("arguments[0].click();", applyFilterBtn);

        return selectedMonths;
    }
    public void sortByPrice() {

        wait.until(ExpectedConditions.elementToBeClickable(sortBtn));
        js.executeScript("arguments[0].click();", sortBtn);

        wait.until(ExpectedConditions.visibilityOfAllElements(sortOptions));

        for (WebElement option : sortOptions) {

            if (option.getText().equals("Price lowest to highest")) {
                option.click();
                break;
            }
        }
    }

    public String getResults() {

        try {

            wait.until(ExpectedConditions.visibilityOf(resultText));

            js.executeScript("arguments[0].scrollIntoView({block:'center'});", resultText);

            String text = resultText.getText();

            String result = text.replaceAll("[^0-9]", "");

            System.out.println("Result: " + result);

            return result;

        } catch (Exception e) {

            System.out.println("Result element not found — Possibly no results");

            return "0";
        }
    }
}