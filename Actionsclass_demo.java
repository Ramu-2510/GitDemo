

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;


public class Actionsclass_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("WebDriver.chrome.driver", "C:\\selenium25new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.com/");
		driver.findElement(By.cssSelector("button[alt='Continue shopping']")).click();
		driver.findElement(By.cssSelector("input[class=a-button-input]")).click();
		
		Actions A = new Actions(driver);// This is a action class for handling the mouse actions and key board actions
		/*After writing the webElement for moving the cursor (we will use moveToElement)
		 * we need to declare the build() bcz this method changes our webElement to ready to execute
		 * For execution we need to declare the perform() 
		 */
		
		A.moveToElement(driver.findElement(By.xpath("//div[@id='nav-link-accountList']"))).contextClick().build().perform();// contextClick used for the right click
		
		//Here keysdown() used for holding the key , doubleClick is used for selecting the text
		A.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("vijju").doubleClick().build().perform();
		
		
	}

}
