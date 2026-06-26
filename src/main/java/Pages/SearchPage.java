package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;

      
        PageFactory.initElements(driver, this);
    }

  

    @FindBy(xpath = "//button[@data-testid='search-icon-button']")
    WebElement searchBtn;

    @FindBy(id = "search-bar-input")
    WebElement searchInput;

    @FindBy(xpath = "//ul[@role='listbox']//li")
    List<WebElement> searchResults;

 

    public void searchShip(String shipName) {

       
        js.executeScript("arguments[0].click();", searchBtn);

        wait.until(ExpectedConditions.visibilityOf(searchInput));

        searchInput.sendKeys(shipName);

      
        wait.until(ExpectedConditions.visibilityOfAllElements(searchResults));

        System.out.println("Total options: " + searchResults.size());

        if (!searchResults.isEmpty()) {

            System.out.println("Clicking: " + searchResults.get(0).getText());

            searchResults.get(0).click();
        }
    }
}
