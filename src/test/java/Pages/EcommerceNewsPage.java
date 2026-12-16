package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseTest.basetest;

public class EcommerceNewsPage extends basetest {

	@FindBy(xpath = "//div[@id=\"secondary-nav-contain_new\"]//ul/li[5]/a")
	WebElement EcommerceLink;
	
	@FindBy(xpath = "(//img[@role='presentation'])[1]")
	WebElement Image;
	
	public EcommerceNewsPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void ecommerceLink() {
		EcommerceLink.click();
	}
	
	public boolean ImageValidation() {
		Actions act = new Actions(driver);
		act.moveToElement(Image).build().perform();
		boolean image1 = Image.isDisplayed();
		return image1;
	}

}


