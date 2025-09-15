package com.ninza.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateProductsPage {
	
	WebDriver driver;
	public CreateProductsPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "productName")
	private WebElement ProductNameEnter;
	
	@FindBy(name = "quantity")
	private WebElement quantityEnter;
	
	@FindBy(name = "price")
	private WebElement priceEnter;
	
	public WebElement getProductNameEnter() {
		return ProductNameEnter;
	}

	public WebElement getQuantityEnter() {
		return quantityEnter;
	}
	
	public void EnterProductNamefromObject(String PN) {
		
		getProductNameEnter().sendKeys(PN);
	}
	
	public void EnterQuantityfromObject(String QT) throws InterruptedException {
		Thread.sleep(1000);
		getQuantityEnter().clear();
		getQuantityEnter().sendKeys(QT);
	}

}
