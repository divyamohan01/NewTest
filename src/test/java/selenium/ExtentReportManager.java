package selenium;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

	/* ExtentReportManager depends on three classes
	ExtentSparkReporter - UI of report
	ExtentReports - common info on report
	ExtentTest -- creating test case entries in report and update status of test methods
	
	*/
	ExtentSparkReporter sparkReporter;
	ExtentReports extent;
	ExtentTest test;
	
	public void onStart(ITestContext context) {
		
		String df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		
	   //Report -- locaation, title, name, theme of report
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/myReport.html" + df);
		sparkReporter.config().setDocumentTitle("Autom Report");
		sparkReporter.config().setReportName("Testnew functionality");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Computer name", "My computer");
		extent.setSystemInfo("Env", "UAT");
		extent.setSystemInfo("DB", "Oracle");
		extent.setSystemInfo("broswer", "chrome");
		
		String os =context.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating system", os);
		
		String br = context.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("browser", br);
		
		
	  }
	
	/*public void onTestStart(ITestResult result) {
	    
		test = extent.createTest(result.getName());
		test.log(Status.PASS, "Test case Passed" + result.getName());
		
	  }*/
	
	public void onTestSuccess(ITestResult result) {
	   
	 test = extent.createTest(result.getName());
	 test.assignCategory(result.getMethod().getGroups());
	 test.log(Status.PASS, "Test case Passed" + result.getName());
		
	 test.log(Status.FAIL, "Test case is failed:" + result.getName());
	 test.log(Status.FAIL, "test case failed due to" + result.getThrowable());
	}
	
	public void onTestFailure(ITestResult result) {
	    test = extent.createTest(result.getName());
	    test.log(Status.FAIL, "Test case is failed:" + result.getName());
		 test.log(Status.FAIL, "test case failed due to" + result.getThrowable());
		 
	}

	
	public void onTestSkipped(ITestResult result) {
	test = extent.createTest(result.getName());
	test.log(Status.SKIP, "test case is skipped" + result.getName());
	
	}
	
		
	public void onFinish(ITestContext context) {
	   extent.flush();
	  }

}
