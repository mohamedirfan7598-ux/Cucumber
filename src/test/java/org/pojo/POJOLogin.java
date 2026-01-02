package org.pojo;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utility.BaseClass;

public class POJOLogin extends BaseClass {
	public POJOLogin() {
		PageFactory.initElements(getDriver(), this);
	}
	
	@FindBy(id="username")
	private WebElement userbx;
	
	@FindBy(id ="password" )
	private WebElement passbx;
	
	@FindBy(id ="login")
	
	private WebElement logbtn;
	
	@FindBy(xpath = "//span[text()='Enter Username']")
	
	private WebElement username;

	public WebElement getUsername() {
		return username;
	}

	public void setUsername(WebElement username) {
		this.username = username;
	}

	public WebElement getUserbx() {
		return userbx;
	}

	public WebElement getPassbx() {
		return passbx;
	}

	public WebElement getLogbtn() {
		return logbtn;
	}

	public WebElement getInpass() {
		return inpass;
	}

	@FindBy(xpath ="//b[contains(text(),'Invalid Login')]")
	private WebElement inpass;
	

}
