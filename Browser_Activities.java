import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_Activities {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\selenium25new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();// This will maximize the window
		driver.get("https://www.flipkart.com/");// By default it will wait untill the total page load
		Thread.sleep(2000);
		driver.navigate().to("https://rahulshettyacademy.com/locatorspractice/");// If any image presents it automatically move to next operation
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();

	}

}
