package com.ninza.crm.campaignstest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.ninza.crm.generic.fileutility.ExcelFileUtility;
import com.ninza.crm.generic.fileutility.PropertyFileUtility;
import com.ninza.crm.objectrepository.HomePage;
import com.ninza.crm.objectrepository.LoginPage;
import com.ninza.crm.webdriverutility.JavaUtility;
import com.ninza.crm.webdriverutility.WebDriverUtility;


public class CreateCampaignWithMandatoryFeildsTest {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		//System.setProperty("webdriver.edge.driver", "C:\\Users\\LENOVO\\Downloads\\edgedriver_win64");
		//WebDriver driver = new EdgeDriver();
		
		 PropertyFileUtility plib = new PropertyFileUtility();
		 ExcelFileUtility elib = new ExcelFileUtility();
		 WebDriverUtility wlib = new WebDriverUtility();
		 JavaUtility jlib = new JavaUtility();
		
		String URL = plib.toGetDataFromPropertiesFile("url");
		String USERNAME = plib.toGetDataFromPropertiesFile("username");
		String PASSWORD = plib.toGetDataFromPropertiesFile("password");
		
		//driver.get(URL);
		//wlib.waitforPageToLoad(driver);
		//driver.findElement(By.id("username")).sendKeys(USERNAME);
		//driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		//driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);
		
		Thread.sleep(3000);
		
		
		HomePage hp= new HomePage(driver);
		hp.getCampaignLink().click();;
		
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		wlib.waitforPageToLoad(driver);
		
		String CNAME = elib.toReadTheDataFromExcel("Campaign", 1, 1);
		String TAGSIZE = elib.toReadTheDataFromExcel("Campaign", 1, 2);
		//Create the campaign
		driver.findElement(By.name("campaignName")).sendKeys(CNAME);
		driver.findElement(By.name("targetSize")).sendKeys(TAGSIZE);
		
		driver.findElement(By.name("expectedCloseDate")).sendKeys(jlib.togetRequiredDate(30));
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		
		WebElement str = driver.findElement(By.xpath("//div[@role='alert']"));
		wlib.waitForVisibilityOfElement(driver, str);
		String SUCCESS = str.getText();
		//System.out.println(str);
		
		if (SUCCESS.contains(CNAME)) {
			System.out.println("The Campaign is successfully Created");
		}
		else {
			System.out.println("Campaign not Created");
		}
		
		driver.findElement(By.xpath("//button[@class='Toastify__close-button Toastify__close-button--success']")).click();
		
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wlib.waitForVisibilityOfElement(driver, icon);
		wlib.mouseHoverOnWebelement(driver, icon);
		driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
		
			
	
		
		//driver.close();

	}

}
