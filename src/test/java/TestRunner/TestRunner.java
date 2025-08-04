package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/resources/Features",
        glue = {"StepDefinitions", "Hooks"},
        plugin = {
                "pretty",
                "html:target/Reports/html-report.html",
                "json:target/Reports/json-report.json"
        },
        monochrome = true,
        tags = "@regression"
)
public class TestRunner extends AbstractTestNGCucumberTests {}