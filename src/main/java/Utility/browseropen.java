package Utility;


import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class browseropen {

	public static WebDriver driver;
	public static ConfigReader config;
	@BeforeClass
	public void openBrowser() throws IOException {
		config = new ConfigReader();

        String browser = config.getProperty("browser");
        String url = config.getProperty("url");

        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.get(url);
    }
		

	
	
	@AfterClass
	public void tearDown() {
		
	//	driver.quit();
	}
	
	

}
