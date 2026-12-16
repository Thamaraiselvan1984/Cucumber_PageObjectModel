package Pages;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

import BaseTest.basetest;

public class HomePage extends basetest {
	
	@FindBy(xpath = "//a[normalize-space()='askmeoffers.com']")
    WebElement askmeofferslinktext; 	

	@FindBy(xpath = "//a[normalize-space()='Home']")
	WebElement homelink;
	
	@FindBy(xpath = "//a[@title='About Us']")
	WebElement AboutUsLink;
	
	@FindBy(xpath = "//a[@title='Our History']")
	WebElement OurHistoryLink;
	
	@FindBy(xpath = "//a[normalize-space()='Breaking News']")
	WebElement BreakingNewsLink;
	
	@FindBy(xpath = "//a[normalize-space()='Ecommerce News']")
	WebElement EcommerceNewsLink;
	
	@FindBy(xpath = "//a[normalize-space()='Health']")
    WebElement healthLink;
	
	@FindBy(xpath = "//a[normalize-space()='Tech']")
	WebElement Techlink; 
	
	@FindBy(xpath = "//ul[@id='menu-social-links-1']/li")
	WebElement socialMedialink;
	
	
	public void askmeofferslinktext() {
		askmeofferslinktext.isDisplayed();
	}
	
	public AboutUsPage AboutUsLink() {
		AboutUsLink.click();
		return new AboutUsPage();
	}
	
	public OurHistoryPage OurHistoryLink() {
		OurHistoryLink.click();
		return new OurHistoryPage();
	}
	
	public BreakingNewsPage BreakingNewsLink() {
		BreakingNewsLink.click();
		return new BreakingNewsPage();
	}
	
	public EcommerceNewsPage EcommerceNewsLink() {
		EcommerceNewsLink.click();
		return new EcommerceNewsPage();
	}
	
	public healthLinkPage healthLink() {
		healthLink.click();
		return new healthLinkPage();
	}
	
	public TechlinkPage Techlink() {
		Techlink.click();
		return new TechlinkPage();
	}
	
	public void SocialLinks() {
		
		List<WebElement> elements = driver.findElements(By.xpath("socialMedialink"));
		
		for(WebElement element : elements) 
		{
		    element.click();
		}
		
		String str = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> itr = windows.iterator();
		
		while(itr.hasNext()) {
			String childwindow = itr.next();
			if(!str.equalsIgnoreCase(childwindow)) {
				driver.switchTo().window(childwindow).close();
			}
			driver.switchTo().window(str);
		}
	}
}
