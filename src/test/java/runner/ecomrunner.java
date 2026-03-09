package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="C:\\Users\\senth\\eclipse-workspace\\cucumberproject\\src\\test\\java\\feature",
		glue="stepdefinitions",
		tags="@Smoke and @Regression",
		plugin={"pretty","html:target/cucumberprojectreport.html"})

public class ecomrunner extends AbstractTestNGCucumberTests{
	
	

}