package com.crm.generic.baseClass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import com.crm.generic.fileUtility.PropertyFileUtility;
import com.crm.generic.webDriverUtility.WebDriverUtility;

public class BaseClass {
	
	WebDriver driver =null;
	PropertyFileUtility propUtility = new PropertyFileUtility();
	WebDriverUtility wlib = new WebDriverUtility();
	
	
	@BeforeClass
	public void launchBrowser() throws IOException {
		String browser = propUtility.getDataFromPropertyFile("Browser");
		
		if(browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}else {
			driver = new ChromeDriver();
		}
		wlib.globalWait(driver);
		
	}
	
	@BeforeMethod
	public void loginToCRM() throws IOException {
		String url = propUtility.getDataFromPropertyFile("URL");
		String userName = propUtility.getDataFromPropertyFile("userName");
		String password = propUtility.getDataFromPropertyFile("password");
		driver.get(url);
		
		driver.findElement(By.name("user_name")).sendKeys(userName);
		driver.findElement(By.name("user_password")).sendKeys(password,Keys.ENTER);
		
		SoftAssert softAsrt = new SoftAssert();
		
		softAsrt.assertAll();


		
	}
	
	@AfterMethod
	public void logOutPage() {
		
	}
	
	@AfterClass
	public void quitBrowser() {
//		driver.quit();
	}

}
