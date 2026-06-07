package mailWorks.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getReportObject() {

		// create extent spark reporter object
		String path = System.getProperty("user.dir") + "//reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);

		// set reporter configuration
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Automation Reports");
		
		ExtentReports extent = new ExtentReports();
		
		// attach reporter to extent reports
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Sonu Kumar");
		return  extent;
		

	}

}
