package com.baseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.pom_classes.LoginClass;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;

public class BaseClass {
	public WebDriver driver = null;
	public PropertyFileUtility property=new PropertyFileUtility();
	public WebDriverUtility webdriver=new WebDriverUtility();
	public ExcelFileUtility excel=new ExcelFileUtility();
	@BeforeSuite
	public void configBS() {
		Reporter.log("database connected", true);
	}
	@Parameters("BROWSER")
	@BeforeClass
	public void configBC(String browser) throws IOException {
		String BROWSER =browser;
				//property.readDataFromProperty("browser");
		// launch the browser
		
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		// maximizing the window
		driver.manage().window().maximize();
		// implicitly wiat
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//before method
	}

	@BeforeMethod
	public void cofigBM() throws IOException {
		String URL= property.readDataFromProperty("url");
        String USERNAME = property.readDataFromProperty("username");
        String PASSWORD = property.readDataFromProperty("password");

		//navigat to the url

		driver.get(URL);
		//locate the un
		LoginClass login=new LoginClass(driver);
		login.getUsername().sendKeys(USERNAME);
		//password
		login.getPassword().sendKeys(PASSWORD);
		//login
		login.getLogin().click();
	}

	@AfterMethod
	public void configAM() {
		Reporter.log("logout", true);
	}

	@AfterClass
	public void configAC() {
	    //quiting the browser
	    webdriver.quitTheBrowser(driver);
	}

	@AfterSuite
	public void configAS() {
		Reporter.log("data base closed ", true);
	}

}
