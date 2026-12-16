package Pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import BaseTest.basetest;

public class BreakingNewsPage extends basetest {

	@FindBy(xpath = "(//table)[1]")
	WebElement table;
	
	@FindBy(xpath = "//section[@id='primary']//table[1]/thead/tr/th")
	WebElement header;
	
	@FindBy(xpath = "//section[@id='primary']//table[1]/tbody/tr/td[1]")
	WebElement brandName;
	
	@FindBy(xpath = "//a[normalize-space()='Breaking News']")
	WebElement BreakingNewsLink;
	
	
	public BreakingNewsPage() {
		PageFactory.initElements(driver, this);
	}
	
	
	public void printHeaders() {
		BreakingNewsLink.click();
		Actions act = new Actions(driver);
		act.moveToElement(table).build().perform();
		List<WebElement> headers = driver.findElements(By.xpath("header"));
		headers.forEach(value1 -> System.out.println(value1.getText()));
		}
		
	public void brandNames() {
		List<WebElement> brandnames = driver.findElements(By.xpath("brandName"));
		brandnames.forEach(value -> System.out.println(value.getText()));
	}
	
}