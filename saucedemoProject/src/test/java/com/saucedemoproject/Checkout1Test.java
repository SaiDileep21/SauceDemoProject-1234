package com.saucedemoproject;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.baseClass.BaseClass;
import com.pom_classes.Cart;
import com.pom_classes.Checkout;
import com.pom_classes.LoginClass;
import com.pom_classes.Products;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;

public class Checkout1Test extends BaseClass{
	@Test
	public void checkout() throws EncryptedDocumentException, IOException {
        String FIRSTNAME = excel.toReadDataFromExcel("sheet1", 1, 0);
        String LASTNAME = excel.toReadDataFromExcel("sheet1", 1, 1);
        String POSTALCODE = excel.toReadDataFromExcel("sheet1", 1, 2);
		
		//loacte the add to cart
		Products products=new Products(driver);
		products.getAddToCart().click();
		//loacte cart
		products.getCart().click();
		//locate the checkout
		Cart cart=new Cart(driver);
		cart.getCheckout().click();
		//locate the first name
		Checkout checkout=new Checkout(driver);
		checkout.getFirstname().sendKeys(FIRSTNAME);
		//locate the lastname
		checkout.getLastname().sendKeys(LASTNAME);
		//locate the postal code
		
		checkout.getPostalcode().sendKeys(POSTALCODE);
		//locate continue
	    checkout.getContinuee().click();
	}


}
