package stepdefinition;

import BaseTest.basetest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class BreakingNewsPage extends basetest {

	Pages.BreakingNewsPage breakingnewspages = new Pages.BreakingNewsPage();
	
	@Given("Verify the headers in the table")
	public void verify_the_headers_in_the_table() {
		breakingnewspages.printHeaders();
	}
	
	
	@When("Verify the brandName in the table")
	public void verify_the_brand_name_in_the_table() {
		breakingnewspages.brandNames();
	}
	
}
