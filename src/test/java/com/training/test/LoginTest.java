package com.training.test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.utilities.ScreenShot;


public class LoginTest extends BaseTest{

	LoginPage loginpage;
	HomePage homepage;
	WebDriver driver;
	ScreenShot screenshot;
	
	@BeforeMethod
	public void beforeMethod() throws Exception {
//		if (driver == null) {
//			WebDriverManager.chromedriver().setup();
//			driver = new ChromeDriver();
//			driver.get("https://selenium-prd.firebaseapp.com");
//		}
	
		driver = launchapplication();
		loginpage = new LoginPage(driver);
		homepage = new HomePage(driver);
		screenshot = new ScreenShot();
	}
	
	@AfterMethod
	public void teardown() throws IOException {
		//driver.close();
		//driver = null;
		screenshot.takescreenshot(driver);
		closeapplication();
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
