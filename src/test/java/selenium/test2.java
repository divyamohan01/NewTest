package selenium;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class test2 {

	public static void main (String args[]) {
		
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		
		driver.manage().window().maximize();
		
		//WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		//mywait.until(ExpectedConditions.visibilityOfElementLocated(By.className("")));
		
		//driver.findElement(By.className("ico-register")).click();
		
		driver.navigate().refresh();
		//driver.navigate().back();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM')]")).click();
		
		Set<String> windowid = driver.getWindowHandles();
		
		/*approach1
		
		List<String> allwindow = new ArrayList<>(windowid);
		
		String parent = allwindow.get(0);
		String child = allwindow.get(1);
		
		apporach2*/
		
		for(String x : windowid) {
			
			String title = driver.switchTo().window(x).getTitle();
				
		if(title.equals("Human Resources Management Software | HRMS | OrangeHRM")) {
		
			driver.close();
		}
			
		}
		
	}
	
}
