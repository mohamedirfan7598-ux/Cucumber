package org.runner;

import org.pojo.POJOLogin;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src\\test\\resources\\features\\login.feature",glue = "org.stepdefinition")

public class Runner extends AbstractTestNGCucumberTests {
	
	

}
