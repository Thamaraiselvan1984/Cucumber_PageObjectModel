package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class EcommerceNewsPage {

	Pages.EcommerceNewsPage ecommercepage = new Pages.EcommerceNewsPage();
		
	@Given("Click on EcommerceNewsPage link")
	public void click_on_ecommerce_news_page_link() {
		ecommercepage.ecommerceLink();
	}
	@When("Verify the image Displayed in the page")
	public void verify_the_image_displayed_in_the_page() {
		ecommercepage.ImageValidation();
	}
}
