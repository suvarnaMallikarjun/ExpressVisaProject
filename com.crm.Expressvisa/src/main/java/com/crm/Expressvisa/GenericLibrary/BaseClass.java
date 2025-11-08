package com.crm.Expressvisa.GenericLibrary;


import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;

import com.Expressvisa.ObjectRepository.*;


public class BaseClass {
	public WebDriver driver;
	Fileutility f=new Fileutility();
	SeleniumUtility sutil=new SeleniumUtility();
	
    @BeforeSuite
		public void databaseconnected() {
			Reporter.log("database connected", true);
			
		}
   // @Parameters("browser")
    @BeforeTest
    public void launchbrowser(@Optional("chrome") String BROWSER ) throws IOException {
    	if(BROWSER.equals("chrome")) {
    		driver=new ChromeDriver();
    	}
    	else if(BROWSER.equals("firefox")) {
    		driver=new FirefoxDriver();
    	}
    	else if(BROWSER.equals("edge")) {
    		driver=new EdgeDriver();
    	}
    	else {
    		driver=new ChromeDriver();
    	}
    	
    	sutil.maximize(driver);
    	sutil.implicitWait(driver);
    	
    	String URL = f.readDataFromProperty("url");
    	sutil.navigeteToApplication(driver, URL);
    	Reporter.log("browser launched successfully",true);
    }
    
    @BeforeMethod
    public void logintoExpressvisa() throws IOException {
    	String un = f.readDataFromProperty("un");
    	String pw = f.readDataFromProperty("pw");
    	LoginPage lp =new LoginPage(driver);
        lp.login(driver, un, pw);
    	Reporter.log("logged in successfully",true);
    }
    
    @AfterMethod
    public void logoutExpressVisa() {
    	HomePage hp=new HomePage(driver);
    	WebElement elment=hp.getLoggedout();
        sutil.mousehover(driver, elment);
        hp.getSignout().click();
    	Reporter.log("logged out sucessfully",true);
    }
    
    @AfterTest
    public void closebrowser() {
    	sutil.closeBrowser(driver);
    	Reporter.log("browser closed sucessfully",true);
    }
    
    @AfterSuite
    public void dissconnectdatabase() {
    	Reporter.log("database disconnected",true);
    }
  }
