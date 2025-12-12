package selenium;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//no main method for testng

	/*login
	 * search
	 * logout
	 * login
	 * adv search
	 * logout
	 */
public class Demo1 {
	
	@BeforeMethod
	void login()
	{
		System.out.println("login");
	}
	@Test(priority = 2)
	void search() {
		System.out.println("logout");
	}
	
	@AfterMethod
	void logout() {
		System.out.println("search");
	}

	@Test(priority = 1)
	void advsearch() {
		System.out.println("adv search");
	}
	
}
