package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	
	//Locators
	
	By EmailField=By.xpath("//input[@type='email']");
	By PasswordField =By.xpath("//input[@type='password']");
	By SignInButton = By.xpath("//button[@type='submit']");
	
	// Constructor
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	//action
	public void enterEmail(String email) {
		driver.findElement(EmailField).sendKeys(email);
	}
	
	public void enterPassword(String password) {
		driver.findElement(PasswordField).sendKeys(password);
	}
	
	public void ClickButton() {
		driver.findElement(SignInButton).click();
	}
}
