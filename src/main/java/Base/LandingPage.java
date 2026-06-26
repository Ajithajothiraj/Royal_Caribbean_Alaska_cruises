package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LandingPage {
	
	
	
	  public static WebDriver driver;
	  
	  
	  
	  public LandingPage(WebDriver driver) { this.driver = driver; }
	  
	  public void openUrl(String url) { driver.get(url); }
	  
	  public void quitDriver() { driver.quit(); }
	 


}
