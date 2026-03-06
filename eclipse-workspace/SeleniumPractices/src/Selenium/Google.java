package Selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Google {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("APjFqb")).sendKeys("EPAM");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Epam']")).click();
		Thread.sleep(3000);
//		driver.findElement(By.id("_v0ehab3mFYbgseMPsquiYA_52")).click();
//		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
