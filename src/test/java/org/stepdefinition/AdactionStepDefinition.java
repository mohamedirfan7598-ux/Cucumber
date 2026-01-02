package org.stepdefinition;

import org.pojo.POJOLogin;
import org.testng.Assert;
import org.utility.BaseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AdactionStepDefinition extends BaseClass {
	
	POJOLogin p;
	@Given("User launch the browser and hit the url")
	public void user_launch_the_browser_and_hit_the_url() {
	    launchBrowser(getDriver());
	    url("https://adactinhotelapp.com/");
	}
	@When("User enters {string} and {string}")
	public void user_enters_and(String username, String password) {
	    p= new POJOLogin();
	    passvalue(p.getUserbx(),username);
	    passvalue(p.getPassbx(),password);
	}
	@Then("user click the login button")
	public void user_click_the_login_button() {
		choose(p.getLogbtn());
	}
	@Then("verify the user navigate to the next search page successfully")
	public void verify_the_user_navigate_to_the_next_search_page_successfully() {
		Assert.assertEquals("https://adactinhotelapp.com/SearchHotel.php", getDriver().getCurrentUrl());
	}
}
