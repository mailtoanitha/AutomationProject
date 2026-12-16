package TestCases;

import static org.testng.Assert.assertTrue;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import POM.LoginPage;
import base.BaseClass;

public class LoginValidation extends BaseClass {
	
	LoginPage login;
	
	@BeforeMethod
	public void loginApp()
	{
		launchBrowser();
		launchUrl("https://www.automationexercise.com/login");
		implicitWait(5);
		login = new LoginPage();
	}
    
	
	@Test()
	@Parameters({"email","password"})
	public void verifyLogin(@Optional("mailtoanitha2023@gmail.com") String email, @Optional("Pranav#15") String password)
	{			
		WebElement username = login.getUsername();
		sendKey(username, email);
		WebElement pass = login.getPassword();
		sendKey(pass, password);
		WebElement submit = login.getLogin();
		click(submit);
		WebElement logout = login.getLogout();
		assertTrue(login.isLogoutDisplayed(logout), "Login failed: Logout link was not displayed on the home page!");
	}
	
	@DataProvider(name="loginData")
	public Object[][] getLoginData()
	{
		return new Object[][]
				{
			{"","Pranav#15"},
			{"mailtoanitha2023@gmail.com",""},
			{"fsdfsdfsd","5yretyr"},
			{ "ewrwr", "Pranav#15" },
			{"",""},
			{ "mailtoanitha2023@gmail.com", "WrongPass123" },
			{"unregistered_user@gmail.com", "Pranav#15" }
			};
	}
	
	@Test(dataProvider="loginData")
	public void verifyWithInvalidLogins(String username, String password)
	{
		sendKey(login.getUsername(), username);
		sendKey(login.getPassword(), password);
		click(login.getLogin());
	
		if (username.isEmpty() || !username.contains("@")) {
	        String emailTooltip = login.getUsername().getDomProperty("validationMessage");
	        System.out.println("Email Tooltip: " + emailTooltip);
	        Assert.assertFalse(emailTooltip.isEmpty(), "Expected HTML5 validation tooltip on email field, but none appeared!");
	    }
	    
	    else if (password.isEmpty()) {
	        String passwordTooltip = login.getPassword().getDomProperty("validationMessage");
	        System.out.println("Password Tooltip: " + passwordTooltip);
	        Assert.assertFalse(passwordTooltip.isEmpty(), "Expected HTML5 validation tooltip on password field, but none appeared!");
	    }
	    
	    else {
	        Assert.assertTrue(login.isErrorMessageDisplayed(), "Expected 'Your email or password is incorrect!' message, but it was not displayed!");
	    }
	}
	
	
	
	@AfterMethod
	public void tearDown()
	{
		quit();
	}
}
