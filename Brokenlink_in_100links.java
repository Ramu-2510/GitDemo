import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Brokenlink_in_100links {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		
		System.setProperty("WebDriver.chrome.driver", "C:\\selenium25new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement> links = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		
		for(WebElement link : links)// Enhanced for loop
		{
			String url = link.getAttribute("href");// Here we take href because in inspect page the link key name is href
			HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			int rescode = conn.getResponseCode();
			
			if(rescode>400)
			{
				System.out.println("The link with text "+link.getText()+" is broken with code "+rescode);
				Assert.assertTrue(false);// It is a hard assertion means if the test fails in 4 link it will automatically stops the execution and leaves the remaining links
				// To avoid this hard assertion there is a concept called softAssertion  
			}
			
		}

	}

}
