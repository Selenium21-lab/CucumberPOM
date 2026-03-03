package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class TestBase {

	private static TestBase testBase;
	private static WebDriver driver;
	
	private TestBase() {
		 Map<String, Object> prefs = new HashMap<String, Object>();
		 //Disable the "save password" pop-up
		 prefs.put("credentials_enabled_service", false);
		 prefs.put("profile.password_managed_enabled", false);
		 //Disable the change your password pop-up related to data breach
		 prefs.put("profile.password_manager_leak_detection", false);
		 
		 //Create ChromeOptions object
		 ChromeOptions options = new ChromeOptions();
		 
		 
		String strBrowser = "chrome";
		options.addArguments("--incognito");
		options.setExperimentalOption("prefs", prefs);
		
		if(strBrowser.equalsIgnoreCase("chrome")) {
			//Chrome preferences
			driver = new ChromeDriver(options);
		}
		else if(strBrowser.equalsIgnoreCase("edge")) {
			//Edge Preferences
			driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
	}
	
	public static void initDriver() {
		if(testBase== null) {
			testBase = new TestBase();
		}
	}
	public static WebDriver getDriver() {
		return driver;
	}
	public static void openURL(String url) {
		driver.get(url);
	}
	public static void tearDown() {
		if(driver!=null) {
			driver.close();
		}
		testBase = null;
	}
}