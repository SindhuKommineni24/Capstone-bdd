package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",  // path to features
    glue = {"StepDefinitions", "Hooks"},       // packages for steps and hooks
    plugin = {"pretty", "html:target/cucumber-report.html"},
    monochrome = true
)
public class MyTestRunner extends AbstractTestNGCucumberTests {
}
