package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import com.training.base.BasePage;

public class HomePage extends BasePage{

//	WebDriver driver;


	public HomePage(WebDriver driver) {
		super(driver);
		//this.driver=driver;
		//PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Home']")
	WebElement home;
	

	public void clickHome() {
		waitforWebElement(home);
		home.click();
		
	}

}
