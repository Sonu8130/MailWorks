package mailWorks.TestComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	WebDriver driver;

	public void initializeDriver() throws IOException {

		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "src\\main\\java\\mailWorks\\resources\\GlobalData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		if (prop.getProperty("browser").contains("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}

	}

	public void tearDown() {
		driver.close();
	}

}
