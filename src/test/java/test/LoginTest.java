package test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import page.LoginPage;
import utils.DriverFactory;

public class LoginTest {
	WebDriver driver;
	LoginPage loginpage;
	
	@BeforeMethod
	public void setup() {
		driver = DriverFactory.initDriver();
		driver.get("https://www.linkedin.com/login");
		loginpage = new LoginPage(driver);
	}
	
	@Test
	public void loginTest() {
		loginpage.enterEmail("dhyanchandrapathak@gmail.com");
		loginpage.enterPassword("LDhyan@2003");
		loginpage.ClickButton();
		System.out.println("Login page exicuted successfully");
	}
	
//	@AfterMethod
//	public void tearDown() {
//		driver.quit();
//	}
}
