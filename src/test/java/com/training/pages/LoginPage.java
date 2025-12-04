package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import com.training.base.BasePage;

public class LoginPage extends BasePage{

	//WebDriver driver; //this driver contains nothing


	public LoginPage(WebDriver driver) {
		super(driver); 
	}

	@FindBy(id = "email_field")
	WebElement email;
	
	@FindBy(id = "password_field")
	WebElement password;
	
	@FindBy(xpath = "//button[text()='Login to Account']")
	WebElement loginButton;
	
	
	public void enterIntoEmail() {
		waitforWebElement(email);
		email.clear();
		email.sendKeys("admin123@gmail.com");
	}
	
	public void enterIntoPassword() {
		waitforWebElement(password);
		password.sendKeys("admin123");
	}
	
	public void clickLogin() {
		loginButton.click();
	}

}
