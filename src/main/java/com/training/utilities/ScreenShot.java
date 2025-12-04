package com.training.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShot {

	public void takescreenshot(WebDriver driver) throws IOException {
		// Capture screenshot using WebDriver's  TakesScreenshot interface
		TakesScreenshot screenshot =((TakesScreenshot)driver);
		// capture screenshot as a file
		File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
		
		Date currentDate = new Date();
		String timestamp = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(currentDate);
		//define the destination path for saving the screenshot
		String filePath = "screenshots\\automationscreenshot"+timestamp+".png";
		// Copy files to specific location 
		File destFile = new File(filePath);
		//copy file from scr to dest
		FileUtils.copyFile(srcFile, destFile);
	}
}
