package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = { "./src/test/resources/Demoblaze_Features/BasicActions.feature" }, glue = {
		"StepDefinition" }, monochrome = true, plugin = { "pretty", "html:target/ActionReport" })

public class Demoblaze_TestRun extends AbstractTestNGCucumberTests {
	
}
