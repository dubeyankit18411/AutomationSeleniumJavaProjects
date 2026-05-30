package tutorialsNinja.register;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC01 {
	@Test 
	public void verifyRegisterWithNewAcc() {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()=\"My Account\"]")).click();
		driver.findElement(By.xpath("//a[text()=\"Register\"]")).click();
		driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys("James");
		driver.findElement(By.xpath("//input[@name=\"lastname\"]")).sendKeys("Bond");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(generateNewEmail());
		driver.findElement(By.xpath("//input[@name='telephone']")).sendKeys("1234567890");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("12345");
		driver.findElement(By.xpath("//input[@name='confirm']")).sendKeys("12345");
		driver.findElement(By.xpath("//input[@name='agree']")).click();
		driver.findElement(By.xpath("//span[text()=\"My Account\"]")).click();
		driver.findElement(By.xpath("//a[text()=\"Register\"]")).click();
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		
		String expectedText= "Your Account Has Been Created!";
		Assert.assertEquals(driver.findElement(By.xpath("//h1[text()=\"Your Account Has Been Created!\"]")).getText(), expectedText);
		driver.findElement(By.xpath("//a[text()=\"Continue\"]")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()=\"Edit your account information\"]")).isDisplayed());
		
		
		driver.quit();

	}
	public String generateNewEmail() {
		Date date =new Date();
		String dateString= date.toString();
		String timestamp= dateString.replaceAll(" ", "").replaceAll("\\:", "");
		return timestamp+"@gmail.com";
		
	}

}
