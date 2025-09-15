package com.ninza.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ninza.crm.webdriverutility.WebDriverUtility;

public class HomePage {
	
	public WebDriver driver;
	
	public HomePage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Campaigns")
	private WebElement campaignLink;
	
	@FindBy(linkText = "Products")
	private WebElement productLinks;
	
	@FindBy(xpath="//span[text()='Create Campaign']")
	private WebElement createCampaignBtn;
	
	@FindBy(className = "user-icon")
	private WebElement userIcon;
	
	@FindBy(className = "dropdown-item logout")
	private WebElement logoutBtn;

	public WebElement getCreateCampaignBtn() {
		return createCampaignBtn;
	}

	public WebElement getUserIcon() {
		return userIcon;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public WebElement getProductLinks() {
		return productLinks;
	}

	public WebElement getCampaignLink() {
		return campaignLink;
	}
	
   
   WebDriverUtility wlib = new WebDriverUtility();
	
   public void HomePageLogout() {
	   
	   wlib.waitForVisibilityOfElement(driver, getUserIcon());
	   wlib.mouseHoverOnWebelement(driver, getLogoutBtn());
	   getLogoutBtn().click();
		
		
	}

}
