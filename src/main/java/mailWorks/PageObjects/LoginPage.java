package mailWorks.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		//super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "user_name")
	WebElement email;

	@FindBy(id = "user_password")
	WebElement password;2

	@FindBy(css = "btn btn-success")
	WebElement loginBtn;
	
	public void goTo(String url) {
		driver.get("https://qa.relevateai.com/auth#/login");
		driver.manage().window().maximize();
	}
	
	
}
