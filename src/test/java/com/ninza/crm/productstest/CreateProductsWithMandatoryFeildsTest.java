package com.ninza.crm.productstest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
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

public class CreateProductsWithMandatoryFeildsTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		//Chromeoptions
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(settings);
		
		//Maximize
		driver.manage().window().maximize();
		
		//Object Creation for Utility Files
		 ExcelFileUtility elib = new ExcelFileUtility();
		 WebDriverUtility wlib = new WebDriverUtility();
		 
		//Data taken from Excel
		String URL = elib.toReadTheDataFromExcel("Login", 1, 1);
		String USERNAME = elib.toReadTheDataFromExcel("Login", 1, 2);
		String PASSWORD = elib.toReadTheDataFromExcel("Login", 1, 3);
		
		//driver.get(URL);
		//wlib.waitforPageToLoad(driver);
		//driver.findElement(By.id("username")).sendKeys(USERNAME);
		//driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		//driver.findElement(By.xpath("//button[@type='submit']")).click();
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);
		
					
		//implicitWait
		wlib.waitforPageToLoad(driver);
		
		HomePage hp = new HomePage(driver);
		hp.getProductLinks().click();
		//driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		
		//Read and write Data
		
		String ProductName = elib.toReadTheDataFromExcel("Products", 2, 1);
		String Quantity = elib.toReadTheDataFromExcel("Products", 2, 2);
		String Price = elib.toReadTheDataFromExcel("Products", 2, 3);
		
		
		driver.findElement(By.name("productName")).sendKeys(ProductName);
		WebElement quat = driver.findElement(By.name("quantity"));
		
		quat.clear();
		quat.sendKeys(Quantity);
		
		WebElement price = driver.findElement(By.name("price"));
		Thread.sleep(2000);
		price.clear();
		price.sendKeys(Price);
		
		WebElement ProdCat = driver.findElement(By.name("productCategory"));
		wlib.select("Electronics", ProdCat);
		
		WebElement vendorID = driver.findElement(By.name("vendorId"));
		wlib.select(vendorID,"VID_003");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		WebElement Successalert = driver.findElement(By.xpath("//div[text()='Product "+ProductName+" Successfully Added']"));
		System.out.println(Successalert.getText());
			
		//Cell c = wb.getSheet("Products").getRow(1).createCell(4);
		//c.setCellType(CellType.STRING);
		//c.setCellValue(Successalert.getText());
		
		//FileOutputStream fso = new FileOutputStream("./resources/TestData Selenium.xlsx");
		//wb.write(fso);
		//wb.close();
		
		driver.close();

	}

}
