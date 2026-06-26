package Pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DetailsPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

  
    public DetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;

        
        PageFactory.initElements(driver, this);
    }

  

    @FindBy(xpath = "//a[contains(text(),'Explore Rhapsody of the Seas')]")
    WebElement exploreBtn;

    @FindBy(xpath = "//a[contains(text(),'SHOP NOW')]")
    WebElement shopNowBtn;

    

    public void clickExplore() {

        wait.until(ExpectedConditions.visibilityOf(exploreBtn));

        js.executeScript("arguments[0].scrollIntoView(true);", exploreBtn);

        exploreBtn.click();
    }

    public void clickShopNow() {

        wait.until(ExpectedConditions.elementToBeClickable(shopNowBtn));

        js.executeScript("arguments[0].click();", shopNowBtn);
    }
}
