package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions (
		features = {"src\\test\\java\\Feature\\EcommerceNewsPage.feature"},
		glue = {"stepdefinition", "hooks"},
		plugin = {"pretty", "json:target/cucumber.json"},
		publish = true
	)

public class EcommerceNewsPageTest extends AbstractTestNGCucumberTests {

}
