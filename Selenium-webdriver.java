//To verify Dynamic content in selenium webdriver.


package Maven_basics;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Task1 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
		
		
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		//Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder = 'Name']")).sendKeys("abcd");
		driver.findElement(By.xpath("//input[@placeholder = 'Email']")).sendKeys("abcd@mail.com");
		driver.findElement(By.xpath("//input[@placeholder = 'Phone Number']")).sendKeys("11234456789");
		
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		driver.findElement(By.cssSelector(".go-to-login-btn")).click();
		
		
		String en = "Bhanu";
		driver.findElement(By.id("inputUsername")).sendKeys(en);
		driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
		
		driver.findElement(By.cssSelector(".signInBtn")).click();
		WebDriverWait w1 = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		WebElement a = driver.findElement(By.tagName("h2"));
		//Thread.sleep(50000);
		w1.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h2"), "Hello"));
		
		
		String s = driver.findElement(By.tagName("h2")).getText();
		String s2 = s.replace("Hello ", "").replace(",", "").trim();
		System.out.println("entered name : "+s2);
		
	
		if(s2.equalsIgnoreCase(en)) {
			System.out.println("successfull : name matches the input");
		}
		else {
			System.out.println("failed : expected" + en +"but found" + s2);
		}
		System.out.println("name found on web page : " + s2);
		driver.close();
	}
	

}


