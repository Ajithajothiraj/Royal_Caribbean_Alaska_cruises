package TestCase;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.LandingPage;

import org.testng.annotations.Parameters;

import Pages.SearchPage;
import Pages.DetailsPage;
import Pages.FilterPage;
import Utils.DriverManager;
import Utils.ExcelUtils;
import Utils.Screenshot;


public class TestPages {
	WebDriver driver;
    LandingPage lp;
    SearchPage sp;
    DetailsPage dp;
    FilterPage fp;

    


 @BeforeClass
 @Parameters("browser")
public void setup(String browser) {

		
	
	    if (browser.equalsIgnoreCase("chrome")) {
	        driver = new ChromeDriver();
	    } 
	    else if (browser.equalsIgnoreCase("edge")) {
	        driver = new EdgeDriver();
	    }


	    DriverManager.setDriver(driver);  

	    driver = DriverManager.getDriver();
	
	    driver.manage().window().maximize();


        lp = new LandingPage(driver);
       lp.openUrl("https://www.royalcaribbean.com/alaska-cruises");


        sp = new SearchPage(driver);
        dp = new DetailsPage(driver);
        fp = new FilterPage(driver);
    }
    
      
    @Test
    public void tests() {
    	
        sp.searchShip("Rhapsody of the Seas");
        dp.clickExplore();
        dp.clickShopNow();

        
        String destination = fp.selectDestination();
        String departure = fp.selectDeparture();
        String nights = fp.selectNumberOfNights();
        List<String> months = fp.selectMonths();
       
        
        

       
        while (months.size() < 4) {
            months.add("");
        }

        fp.sortByPrice();

        String result = fp.getResults();
     
        ExcelUtils.writeDataIntoExcel(
                months,
                destination,
                departure,
                nights,
                result
        );

       
    }
    
    @AfterMethod
    public void captureFailure(ITestResult result) {

        if (ITestResult.FAILURE == result.getStatus()) {
            Screenshot.captureScreenshot(driver, result.getName());
        }
    }


    @AfterClass
    public void tearDown() {

Screenshot.captureScreenshot(DriverManager.getDriver(), "FinalState");

    DriverManager.quitDriver();   

    System.out.println("Browser closed");

	}
}
