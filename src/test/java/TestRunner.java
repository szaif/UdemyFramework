import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/Features",
        glue = "Stepdefinations",
        plugin = {"pretty", "html:target/cucumber-reports.html", "json:target/cucumber.json"},
        monochrome = true

)


public class TestRunner extends io.cucumber.testng.AbstractTestNGCucumberTests
{


}
