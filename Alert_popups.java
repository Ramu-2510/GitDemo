import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_popups {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String text = "Ramu";
		System.setProperty("webdriver.chrome.driver", "C:\\selenium25new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("name")).sendKeys(text);
		driver.findElement(By.cssSelector("input[id='alertbtn']")).click();
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(2000);
		// For all kind of positive buttons on popup we can use accept method
		driver.switchTo().alert().accept();// Here alrets used to switch the popups in webpage and handle it
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='confirmbtn']")).click();
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
		//For all kind of negative buttons on popup we can use dismiss method
		driver.switchTo().alert().dismiss();

	}

}
