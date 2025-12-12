package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class test1 {

	public static void main(String[] arg)
	{
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");	
		//driver.close();
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getPageSource());
		
		System.out.println(driver.getCurrentUrl());
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		String winid = driver.getWindowHandle();
		System.out.println(winid);
		
		List<WebElement> imge = driver.findElements(By.tagName("img"));
		System.out.println("No of images:" +imge.size());
		/*for(int i = 0; i<imge.size(); i++) {
			System.out.println(imge.get(i));
		}
		*/
		//driver.switchTo().alert().accept();
		
		
		
	}
}
