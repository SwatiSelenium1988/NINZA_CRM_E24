package com.ninza.crm.objectrepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ninza.crm.generic.fileutility.ExcelFileUtility;
import com.ninza.crm.webdriverutility.JavaUtility;

public class CreateCampaignPage {
	
	WebDriver driver;
	
	public CreateCampaignPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "campaignName")
	private WebElement CampaignName;
	
	@FindBy(name = "targetSize")
	private WebElement TargetSize;
	
	@FindBy(name = "expectedCloseDate")
	private WebElement ExpectedClosedate;

	public WebElement getCampaignName() {
		return CampaignName;
	}

	public WebElement getTargetSize() {
		return TargetSize;
	}

	public WebElement getExpectedClosedate() {
		return ExpectedClosedate;
	}
	
	public ExcelFileUtility elib = new ExcelFileUtility();
	public JavaUtility jlib = new JavaUtility();
	
	public void EntercampaignData() throws EncryptedDocumentException, IOException {
		String CNAME = elib.toReadTheDataFromExcel("Campaign", 1, 1);
		String TAGSIZE = elib.toReadTheDataFromExcel("Campaign", 1, 2);
		getCampaignName().sendKeys(CNAME);
		getTargetSize().sendKeys(TAGSIZE);
		getExpectedClosedate().sendKeys(jlib.togetRequiredDate(30));
	}

}
