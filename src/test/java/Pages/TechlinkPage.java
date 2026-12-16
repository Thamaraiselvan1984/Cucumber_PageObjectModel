package Pages;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import BaseTest.basetest;
import org.testng.Assert;

public class TechlinkPage extends basetest {
	
	@FindBy(xpath = "(//a[normalize-space()='Tech'])[1]")
    WebElement Tech;
	
	@FindBy(xpath = "(//title[normalize-space()='Tech Coupon, Promo Codes & Offers'])[1]")
	WebElement pageTitle;
	
	@FindBy(xpath = "(//span[@class='page-description'])[1]")
	WebElement techHeader;
	
	@FindBy(xpath = "(//table)[1]")
	WebElement table;
	
	@FindBy(xpath = "(//table)[1]/thead/tr/th")
	WebElement head;
	
	@FindBy(xpath = "(//table)[1]/tbody/tr/td")
	WebElement brand;
	
	public TechlinkPage() {
	PageFactory.initElements(driver, this);
	}
	
	public void techPage() {
		Tech.click();
	}
	
	public void pageTitle() {
		System.out.println(pageTitle.getText());
		
	}
	
	public void techHeader()
	{
		String techheader = techHeader.getText();
		String Expected = "Tech";
		Assert.assertEquals(techheader, Expected);
	}
	
	public void header() {
	Actions act = new Actions(driver);
	act.moveToElement(table).build().perform();	
	List<WebElement> head = driver.findElements(By.xpath("head"));
    for(WebElement heads : head) {
    	String str = heads.getText();
    	System.out.println(str);
    }
	}
	
    public void brand() {
    List<WebElement> brand = driver.findElements(By.xpath("brand"));
    for(WebElement brands : brand) {
    	String str1 = brands.getText();
    	System.out.println(str1);
    }
    }
	
	
}
