package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo2 {
	WebDriver driver;
	//open url
	@BeforeTest
	void launchurl() {

		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}

	@Test(priority=1, dataProvider="data")
	void login(String username, String password) throws InterruptedException {
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("submit")).click();
		
	
		//Thread.sleep(2000);
		boolean logged_in = driver.findElement(By.xpath("//h1[contains(text(), 'Logged In')]")).isDisplayed();
		if(logged_in == true) {
		driver.findElement(By.xpath("//a[contains(text(), 'Log out')]")).click();	
		Assert.assertTrue(logged_in);
		}
		else {
			Assert.fail();
		}
	}
	
	@AfterTest
	 void teardown() {
		 
		 driver.close();
		 
	 }
	 
	 @DataProvider(name="data")
	 Object[][] loginData() {
		 Object data[][]= {{"student","Password113"}, {"student","Password123"}, {"student","Password12"} };
		 return data;
		 
	 }
	 
	 

}
