package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class ParalleltestingDemo {
	WebDriver driver;
	@Parameters({"browser"})
	@BeforeClass
	void setup(String br) {
		switch(br) {
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver() ; break;
		default: System.out.println("Invalid browser");
		return;
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test
	void testLogo() {
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		
		boolean img_logo = driver.findElement(By.className("custom-logo")).isDisplayed();
		Assert.assertEquals(img_logo, true);
	}

	@Test
	void testTitle() {
		Assert.assertEquals(driver.getTitle(), "Test Login | Practice Test Automation");

	}
	@Test
	void testUrl() {
		Assert.assertEquals(driver.getCurrentUrl(), "https://practicetestautomation.com/practice-test-login/");
		
	}
	
	@AfterClass
	void tearDown() {
		
		driver.close();
	}
}

