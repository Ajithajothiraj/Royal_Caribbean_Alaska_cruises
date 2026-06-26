package Utils;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;



public class Screenshot {

	public static void captureScreenshot(WebDriver driver, String name) {

	        TakesScreenshot ts = (TakesScreenshot) driver;

	        File src = ts.getScreenshotAs(OutputType.FILE);

	        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

	        File dest = new File("Screenshots/" + name + "_" + timestamp + ".png");

	        try {
	            FileUtils.copyFile(src, dest);
	            System.out.println("Screenshot saved: " + dest.getPath());

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	
	
}
