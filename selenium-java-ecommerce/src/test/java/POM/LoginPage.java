package POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseClass;

public class LoginPage extends BaseClass {
	
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="(//input[@placeholder='Email Address'])[1]")
	private WebElement username;
	
	
	@FindBy(xpath="//input[@placeholder='Password']")
	private WebElement password;
	
	
	@FindBy(xpath="//button[@data-qa='login-button']")
	private WebElement login;
	
	@FindBy(xpath="//a[@href='/logout']")
	private WebElement logout;
	
	public boolean isLogoutDisplayed(WebElement logout)
	{
		try
		{
			return logout.isDisplayed();
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	@FindBy(xpath="//p[text()='Your email or password is incorrect!']")
	private WebElement errorMessage;
	
	public boolean isErrorMessageDisplayed() {
		try {
			return errorMessage.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public WebElement getUsername() {
		return username;
	}


	public WebElement getPassword() {
		return password;
	}


	public WebElement getLogin() {
		return login;
	}
	
	public WebElement getLogout() {
		return logout;
	}

}
