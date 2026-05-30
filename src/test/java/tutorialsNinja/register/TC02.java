package tutorialsNinja.register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC02 {
	@Test 
	public void verifyAlerts() {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()=\"My Account\"]")).click();
		driver.findElement(By.xpath("//a[text()=\"Register\"]")).click();
		driver.findElement(By.xpath("//span[text()=\"My Account\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Continue\"]")).click();
		
		String nameWarning= "First Name must be between 1 and 32 characters!";
		Assert.assertEquals(driver.findElement(By.xpath("//div[text()='First Name must be between 1 and 32 characters!']")).getText(), nameWarning);
		
		driver.quit();
		

	}

}
