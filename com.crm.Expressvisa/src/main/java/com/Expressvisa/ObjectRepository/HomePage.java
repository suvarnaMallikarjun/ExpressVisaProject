package com.Expressvisa.ObjectRepository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy (xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement loggedout;
	
	@FindBy(linkText="Sign Out")
	private WebElement signout;
	
	@FindBy(linkText="Calendar")
	private WebElement  calenderlink;
	
	
	@FindBy(linkText="Leads")
	private WebElement leadslink ;
	
	
	@FindBy(linkText="Organizations")
	private WebElement  organizationslink;  

	
	public WebElement getCalenderlink() {
		return calenderlink;
	}

	public void setCalenderlink(WebElement calenderlink) {
		this.calenderlink = calenderlink;
	}

	public WebElement getLeadslink() {
		return leadslink;
	}

	public void setLeadslink(WebElement leadslink) {
		this.leadslink = leadslink;
	}

	public WebElement getOrganizationslink() {
		return organizationslink;
	}

	public void setOrganizationslink(WebElement organizationslink) {
		this.organizationslink = organizationslink;
	}

	public WebElement getContactslink() {
		return contactslink;
	}

	public void setContactslink(WebElement contactslink) {
		this.contactslink = contactslink;
	}

	public WebElement getOpportunitieslink() {
		return opportunitieslink;
	}

	public void setOpportunitieslink(WebElement opportunitieslink) {
		this.opportunitieslink = opportunitieslink;
	}

	public WebElement getProductslink() {
		return productslink;
	}

	public void setProductslink(WebElement productslink) {
		this.productslink = productslink;
	}

	public WebElement getDocumentslink() {
		return documentslink;
	}

	public void setDocumentslink(WebElement documentslink) {
		this.documentslink = documentslink;
	}

	public WebElement getEmailLink() {
		return emailLink;
	}

	public void setEmailLink(WebElement emailLink) {
		this.emailLink = emailLink;
	}

	public WebElement getTroubleTicketslink() {
		return troubleTicketslink;
	}

	public void setTroubleTicketslink(WebElement troubleTicketslink) {
		this.troubleTicketslink = troubleTicketslink;
	}

	public WebElement getDashboardlink() {
		return dashboardlink;
	}

	public void setDashboardlink(WebElement dashboardlink) {
		this.dashboardlink = dashboardlink;
	}

	public WebElement getMoreLink() {
		return moreLink;
	}

	public void setMoreLink(WebElement moreLink) {
		this.moreLink = moreLink;
	}

	public void setLoggedout(WebElement loggedout) {
		this.loggedout = loggedout;
	}

	public void setSignout(WebElement signout) {
		this.signout = signout;
	}



	@FindBy(linkText="Contacts")
	private WebElement  contactslink;
	
	@FindBy(linkText="Opportunities")
	private WebElement  opportunitieslink;
	
	@FindBy(linkText="Products")
	private WebElement productslink;
	
	@FindBy(linkText="Documents ")
	private WebElement documentslink;
	
	@FindBy(linkText="Email")
	private WebElement  emailLink;
	
	@FindBy(linkText="Trouble Tickets")
	private WebElement troubleTicketslink;
	
	@FindBy(linkText="Dashboard")
	private WebElement  dashboardlink;
	
	@FindBy(linkText="More")
	private WebElement moreLink ;
	
	
	
	
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}

	public WebElement getLoggedout() {
		return loggedout;
	}

	

	public WebElement getSignout() {
		// TODO Auto-generated method stub
		return signout;
	}
	

}