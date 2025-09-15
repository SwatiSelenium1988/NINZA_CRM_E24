package com.ninza.crm.campaignstest;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.ninza.crm.baseclass.BaseClass;
import com.ninza.crm.objectrepository.CampaignPage;
import com.ninza.crm.objectrepository.CreateCampaignPage;
import com.ninza.crm.objectrepository.HomePage;
import com.ninza.crm.objectrepository.LoginPage;

public class CreateCampaignTest extends BaseClass{
	
	@Test
	public void createCamapignWithMandataoryFieldsTest() throws IOException, InterruptedException {
		
		// Click on campaign link in home page
		HomePage hp= new HomePage(driver);
		hp.getCampaignLink().click();;
		
		// Click on create campaign
		hp.getCreateCampaignBtn().click();
		
		wlib.waitforPageToLoad(driver);
		
		// Create campaign with Mandatory fields
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.EntercampaignData();
		//submit the Campaign
		CampaignPage cp = new CampaignPage(driver);
		cp.createCampaignSubmitBtn();
		
		
		WebElement str = driver.findElement(By.xpath("//div[@role='alert']"));
		wlib.waitForVisibilityOfElement(driver, str);
		String SUCCESS = str.getText();
		
		
		if (SUCCESS.contains("Successfully Added")) {
			System.out.println("The Campaign is successfully Created");
		}
		else {
			System.out.println("Campaign not Created");
		}
		
		driver.findElement(By.xpath("//button[@class='Toastify__close-button Toastify__close-button--success']")).click();
		
		
	}
	@Test
	public void createCampaignWithExpectedCloseDateTest() throws IOException, InterruptedException {
		String URL = plib.toGetDataFromPropertiesFile("url");
		String USERNAME = plib.toGetDataFromPropertiesFile("username");
		String PASSWORD = plib.toGetDataFromPropertiesFile("password");
		
		driver.get(URL);
		wlib.waitforPageToLoad(driver);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		wlib.waitforPageToLoad(driver);
		
		String CNAME = elib.toReadTheDataFromExcel("Campaign", 1, 1);
		String TAGSIZE = elib.toReadTheDataFromExcel("Campaign", 1, 2);
		//Create the campaign
		driver.findElement(By.name("campaignName")).sendKeys(CNAME);
		driver.findElement(By.name("targetSize")).sendKeys(TAGSIZE);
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
		
	}
	

}
