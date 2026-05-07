package com.crm.generic.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class PropertyFileUtility {
	
	public String getDataFromPropertyFile(String key) throws IOException {
		//1. Get the file using FileInputStream
		FileInputStream fis = new FileInputStream("./appConfigurationData/propertyFile.properties");
		Properties prop = new Properties();
		prop.load(fis);
		return prop.getProperty(key).toString();
	}
	

}
