package com.training.test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;


public class HomeTest extends BaseTest{

	LoginPage loginpage;
	HomePage homepage;
	WebDriver driver;
	
	@BeforeMethod
	public void beforeMethod() throws Exception {
//		if (driver == null) {
//			WebDriverManager.chromedriver().setup();
//			driver = new ChromeDriver();
//			driver.get("https://selenium-prd.firebaseapp.com");
//		}
//		
		driver = launchapplication();
		loginpage = new LoginPage(driver);
		homepage = new HomePage(driver);
	}
	
	@AfterMethod
	public void teaddown() {
		driver.close();
		driver = null;
	}
	@Test
	public void loginwithvalidCredentials() {
//		LoginPage loginpage = new LoginPage();
		loginpage.enterIntoEmail();
		loginpage.enterIntoPassword();
		loginpage.clickLogin();
		homepage.clickHome();
	}
	
	@Test
	public void loginwithInvalidCredentials() {
	//	LoginPage loginpage = new LoginPage();
		loginpage.enterIntoEmail();
		loginpage.enterIntoPassword();
		loginpage.clickLogin();
		homepage.clickHome();
	}
}
