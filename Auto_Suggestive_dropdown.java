import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_Suggestive_dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name = "ind";
		System.setProperty("webdriver.chrome.driver", "C:\\selenium25new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys(name);
		Thread.sleep(2000);
		// If we want to collect the more than one element we will go to findelements for this we need to implement List<webElement>
		List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));
		for(WebElement option :options)//Enhanced for loop
		{
			if(option.getText().equalsIgnoreCase("India"))// Here equalsIgnoreCses used to validate the date is present or not
			{
			option.click();
			break;//This will stop the execution after we got what we need
		}

	}
	}
}


