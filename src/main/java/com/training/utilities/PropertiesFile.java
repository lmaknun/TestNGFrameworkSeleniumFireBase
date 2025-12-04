package com.training.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class PropertiesFile {
	static FileInputStream fileInputStream;
	
	public String getProperty (String key) throws Exception {
		//path
		String filepath ="properties\\application.properties";
		//2. convert the path to object
		try {
			fileInputStream = new FileInputStream(filepath);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		//3. Convert this file Object to properties Object
			Properties prop = new Properties();
			prop.load(fileInputStream);
			
			String value = prop.getProperty(key);
			return value;
	
	}
}
