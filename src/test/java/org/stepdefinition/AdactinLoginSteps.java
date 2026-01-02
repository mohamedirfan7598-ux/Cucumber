package org.stepdefinition;

import org.pojo.POJOLogin;
import org.testng.Assert;
import org.utility.BaseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AdactinLoginSteps extends BaseClass{
	POJOLogin pd;
	@Given("User launch the browser and hit the url")
	public void user_launch_the_browser_and_hit_the_url() {
	launchBrowser(getDriver());
	url("https://adactinhotelapp.com/");
	}
	@When("User enters valid user name and password")
	public void user_enters_valid_user_name_and_password() {
		pd= new POJOLogin();
	    passvalue(pd.getUserbx(), "irfan960066");
	    passvalue(pd.getPassbx(), "79HA97");
	}
	@Then("user click the login button")
	public void user_click_the_login_button() {
	    choose(pd.getLogbtn());
	}
	@Then("verify the user logged in the application successfully")
	public void verify_the_user_logged_in_the_application_successfully() {
		Assert.assertEquals("https://adactinhotelapp.com/SearchHotel.php", getDriver().getCurrentUrl());
	}

}
