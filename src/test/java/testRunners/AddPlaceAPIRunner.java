package testRunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/features",
	    glue = { "stepDefinitions", "resources" },
	    plugin = {
	        "pretty",
	        "json:target/jsonReports/cucumber.json",    // important for reports
	        "html:target/htmlReports/cucumber-html-report.html"
	    }
	)
	public class AddPlaceAPIRunner extends AbstractTestNGCucumberTests {
	}
