package MultipleBrowserParallel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class TestDemo {
	WebDriver driver;
	String BaseUrl = "https://www.nopcommerce.com/en";

	@Parameters("browserName")
	@BeforeTest
	public void setUp(String browserName) {
		System.out.println("Browser name is.." + browserName);

		if (browserName.equalsIgnoreCase("Chrome") || browserName.equalsIgnoreCase("GC")
				|| browserName.equalsIgnoreCase("Google Chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"C:\\SeleniumCompleteProgram\\Handlings Radio Button In Selenium\\Chrome Browser Jars\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("FF") || browserName.equalsIgnoreCase("Firefox")
				|| browserName.equalsIgnoreCase("Mozila")) {
			System.setProperty("webdriver.gecko.driver",
					"C:\\SeleniumCompleteProgram\\Handlings Radio Button In Selenium\\Firefox Driver Jars\\geckodriver.exe");
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("Edge") || browserName.equalsIgnoreCase("EG")
				|| browserName.equalsIgnoreCase("Microsoft Edge")) {
			System.setProperty("webdriver.edge.driver",
					"C:\\SeleniumCompleteProgram\\CrossBrowserTesting\\Edge Driver Jars\\msedgedriver.exe");
			driver = new EdgeDriver();
		}
	}

	@Test
	public void BrowserTest() throws Exception {
		driver.get(BaseUrl);
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
