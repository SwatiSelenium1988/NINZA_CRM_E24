package com.ninza.crm.baseclass;

import org.testng.annotations.Test;

import com.ninza.crm.generic.fileutility.ExcelFileUtility;
import com.ninza.crm.generic.fileutility.PropertyFileUtility;
import com.ninza.crm.objectrepository.HomePage;
import com.ninza.crm.objectrepository.LoginPage;
import com.ninza.crm.webdriverutility.JavaUtility;
import com.ninza.crm.webdriverutility.WebDriverUtility;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseClass {
  
	public PropertyFileUtility plib = new PropertyFileUtility();
	public ExcelFileUtility elib = new ExcelFileUtility();
	public JavaUtility jlib = new JavaUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	
	public WebDriver driver;
	public static WebDriver sdriver=null;
	
  @BeforeMethod
  public void beforeMethod() throws IOException {
	  String URL = plib.toGetDataFromPropertiesFile("url");
		String USERNAME = plib.toGetDataFromPropertiesFile("username");
		String PASSWORD = plib.toGetDataFromPropertiesFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);
		driver.manage().window().maximize();
  }

  @AfterMethod
  public void afterMethod() {
	  HomePage hp1 = new HomePage(driver);
	  hp1.HomePageLogout();
  }

  @BeforeClass
  public void beforeClass() throws InterruptedException {
	  ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		driver = new ChromeDriver(settings);
				Thread.sleep(2000);
				sdriver = driver;
  } 

  @AfterClass
  public void afterClass() {
	  driver.quit();
  }

  @BeforeTest
  public void beforeTest() {
  }

  @AfterTest
  public void afterTest() {
  }

  @BeforeSuite
  public void beforeSuite() {
  }

  @AfterSuite
  public void afterSuite() {
  }

}
