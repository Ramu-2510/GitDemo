import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks_handlings {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		
		System.setProperty("WebDriver.chrome.driver", "C:\\selenium25new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//Broken URl 
		/*step-1 Is to get all urls tied up to the links using selenium
		 * java methods will call urls and get you the status code
		 * If status code > 400 then the url is not working --> link which tied to url is broken
		 * 
		 */
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String url = driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");//we have to store the link in a variable
		
		/*we have to call the openConnection() , is presented in URL class
		 * we have to create a object for the URL class 
		 * for calling openConnection() method we have to call object.method
		 * The return type of openConnection() is Http connection
		 */
		HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
		conn.setRequestMethod("HEAD");
		int rescode = conn.getResponseCode();
		
		System.out.println(rescode);

	}

}
