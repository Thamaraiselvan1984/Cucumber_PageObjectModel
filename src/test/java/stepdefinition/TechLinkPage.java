package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import Pages.TechlinkPage;
import io.cucumber.java.en.And;

public class TechLinkPage {

	TechlinkPage techlinkpage = new TechlinkPage();
	
	@Given("Click on Tech page link")
	public void Click_on_Tech_page_link() {
		techlinkpage.techPage();
	}
	
    @And("Verify the page title")
    public void Verify_the_page_title() {
    	techlinkpage.pageTitle();
    }
    
    @When("Verify the page header")
    public void Verify_the_page_header() {
    	techlinkpage.techHeader();
    }
    
    
    @And("Verify the webtable header") 
    public void Verify_the_webtable_header() {
    	techlinkpage.header();
    }
    
    @And("Verify the BrandName in the Webtable") 
    public void Verify_the_BrandName_in_the_Webtable() {
    	techlinkpage.brand();
    }
	
}
