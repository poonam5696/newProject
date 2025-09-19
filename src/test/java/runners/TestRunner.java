package runners;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		//tags = "@ValidCredentials",
		  tags = "@InvalidCredentials",
		//tags = "@ValidCredentials or @InvalidCredentials" //Run scenarios with either one tag (OR condition)
		//tags = "@ValidCredentials and @InvalidCredentials"//Run scenarios with both tags together (AND condition)
        features = "src/test/resources/features",
        glue = "stepDefinitions",
        plugin = { "pretty", // For console output
                "html:target/cucumber-reports/cucumber.html", // Basic HTML report
                "json:target/cucumber-reports/cucumber.json" // For external reporting tools
               
		}
    )
public class TestRunner extends AbstractTestNGCucumberTests{

}
