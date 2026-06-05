package testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		 features = "src/test/resources/FeatureFiles",

	        glue = "stepdefinitions",

	        monochrome = true,

	        dryRun = false,

	        plugin = {

	                "pretty",

	                "html:target/CucumberReports/report.html",

	                "json:target/CucumberReports/report.json",

	                "junit:target/CucumberReports/report.xml"

	        }
		
		)

public class TestRunner extends AbstractTestNGCucumberTests {
}
