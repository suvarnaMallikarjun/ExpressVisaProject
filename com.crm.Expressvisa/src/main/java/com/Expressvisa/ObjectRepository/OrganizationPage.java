package com.Expressvisa.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
@FindBy(xpath="Create Organization...")
private WebElement plusicon;

public OrganizationPage(WebDriver driver) {
	PageFactory.initElements( driver,this);
}
public WebElement getPlusicon() {
	return plusicon;
	
}
}
