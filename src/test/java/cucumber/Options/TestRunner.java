package cucumber.Options;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/features", glue = { "stepDefinitions" }, plugin = "json:target/jsonReports/Monisha-Reports.json") //tags= "@DeletePlace"
public class TestRunner {

}
//Maven run
//cd path
//mvn clean test

//mvn test -Dcucumber.filter.tags="@AddPlace" - use this command to execute only the scenario tagged
// mvn test -Dcucumber.options="--tags @AddPlace" - old

//java -jar jenkins.war -httpPort=9090 - Jenkins initialization