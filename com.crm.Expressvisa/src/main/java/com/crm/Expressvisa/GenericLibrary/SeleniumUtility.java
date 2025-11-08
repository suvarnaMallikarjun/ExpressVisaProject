package com.crm.Expressvisa.GenericLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SeleniumUtility {
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void navigeteToApplication(WebDriver driver,String url) {
		driver.get(url);
	}
	
	public void mousehover(WebDriver driver,WebElement address) {
		Actions a=new Actions(driver);
		a.moveToElement(address).perform();
		
	}
	
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}

	
}
