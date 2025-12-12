package selenium;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class myListener implements ITestListener {
	
/*2 ways to create listerner class
 * Listerner is used to listen the exectuion results after completin the test execution
	1. ITestListener -- interface -- implements kyword
	2.TestListener -- class  -- extends keyword
class listerner implements ITestListener
class listerner extends TestListererAdapter
*/
	public void onStart(ITestContext context) {
	    // not implemented
	  }
	
	public void onTestStart(ITestResult result) {
	    // not implemented
	  }
	
	public void onTestSuccess(ITestResult result) {
	    // not implemented
	  }
	
	public void onTestFailure(ITestResult result) {
	    // not implemented
	  }

	
	public void onTestSkipped(ITestResult result) {
	    // not implemented
	  }
	
		
	public void onFinish(ITestContext context) {
	    // not implemented
	  }
	
}
