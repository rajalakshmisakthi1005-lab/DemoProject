package runas;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
        features = "src/test/resources/Features",       // path to feature files
        glue = {"stepdefinition"},                      // step definition package
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",   // HTML report
                "json:target/cucumber-reports/cucumber.json",   // JSON report
                "junit:target/cucumber-reports/cucumber.xml"    // JUnit report
        },
        monochrome = true,        // cleaner console output
        tags = "@smoke or @datatable"   // run scenarios with these tags
)
public class TestRunner {
}
