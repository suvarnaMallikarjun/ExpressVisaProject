package com.Expressvisa.ObjectRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy (name="user_name")
	private WebElement untbx;
	
	@FindBy (name = "user_password")
	private WebElement pwtbx;
	
	@FindBy (id="submitButton")
	private WebElement lgbtx;
	
	//initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getUntbx() {
		return untbx;
		
	}
	public WebElement getPwtbx() {
		return pwtbx;
	}
	public WebElement getLgbtx() {
		return lgbtx;
	}
	
	
	//business logic
	public void login(WebDriver driver,String un, String pw) {
		LoginPage lp=new LoginPage(driver);
		lp.getUntbx().sendKeys(un);
		lp.getPwtbx().sendKeys(pw);
		lp.getLgbtx().click();
	}
	

}