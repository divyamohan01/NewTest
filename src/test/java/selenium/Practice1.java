package selenium;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Practice1 {
	
	
	WebDriver driver;
	@BeforeClass
	void launchUrl() {
	driver = new ChromeDriver();
	driver.get("https://tutorialsninja.com/demo/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	}
	
	@Test(priority=1)
	void hompage() throws InterruptedException {
	WebElement ele_Desktop = driver.findElement(By.xpath("//a[text()='Desktops']"));
	Actions a = new Actions(driver);
	a.moveToElement(ele_Desktop).build().perform();
	
	Thread.sleep(600);
	
	driver.findElement(By.xpath("//a[text()='Show AllDesktops']")).click();
	
	Thread.sleep(100);
	List<WebElement> all_links = driver.findElements(By.xpath("//div[@class='caption']/descendant::a"));
	
	System.out.println("Number of links:" +all_links.size());
	
	for(WebElement link : all_links) {
		System.out.println(link.getText());
	}
	
	
	}
	
	@Test(dependsOnMethods="hompage")
	public void captureScreenshot() throws IOException {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		
		String df = new SimpleDateFormat("yyyy.mm.dd.hh.mm").format(new Date());
		System.out.println(df);
		//String targetpath = ".\\screenshots" + df + ".png";
		File targetfile = new File("C:\\Users\\umash\\eclipse-workspace\\selenium\\screenshots\\TC.png");
		
		FileUtils.copyFile(sourcefile, targetfile);
		 System.out.println("Screenshot saved to: " + targetfile.getAbsolutePath());
		
	}
	
	@AfterClass
	void teardown() {
		driver.close();
		
	}
	public static void main(String[] args) throws InterruptedException, IOException {
		Practice1 pc= new Practice1();
		pc.launchUrl();
		pc.hompage();
		pc.captureScreenshot();
		
	}

}
