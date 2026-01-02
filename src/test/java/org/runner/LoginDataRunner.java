package org.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src\\test\\resources\\features\\logindatas.feature",
glue ="org.stepdefinition.AdactionStepDefinition")

public class LoginDataRunner extends AbstractTestNGCucumberTests {
	
}
