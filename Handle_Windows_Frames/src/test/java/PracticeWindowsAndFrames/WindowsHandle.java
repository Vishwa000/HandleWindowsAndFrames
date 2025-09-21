package PracticeWindowsAndFrames;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandle {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\ASUS\\git\\Webdriver\\Webdriver\\target\\chromedriver.exe"); // launch Chrome browser

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/"); // Pass the URL using get();
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@type = 'text']")).sendKeys("redmi", Keys.ENTER);
		driver.findElement(By.xpath("(//div[@class = 'KzDlHZ'])[1]")).click();
		driver.findElement(By.xpath("(//div[@class = 'KzDlHZ'])[2]")).click();
		driver.findElement(By.xpath("(//div[@class = 'KzDlHZ'])[3]")).click();
		driver.findElement(By.xpath("(//div[@class = 'KzDlHZ'])[4]")).click();

		Set<String> urls = driver.getWindowHandles();
		List<String> list = new ArrayList<String>(urls);

		Thread.sleep(3000);
		driver.switchTo().window(list.get(4));

	}

}
