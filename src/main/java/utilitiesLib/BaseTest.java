package utilitiesLib;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;

import repo.Pages.DashboardPage;
import repo.Pages.LoginPage;

public class BaseTest {

	//Utilities
	public WebUtilities web=new WebUtilities();
	public AndroidUtilities and=new AndroidUtilities();
	public IosUtilities ios=new IosUtilities();
	public DesktopUtilities win=new DesktopUtilities();
	public CommonUtilities util=new CommonUtilities();
	
	//Pages
	public LoginPage loginPage=new LoginPage();
	public DashboardPage dashboradPage=new DashboardPage();
	
	@AfterMethod
	public void tearDown(ITestResult result)
	{
		 String testName = result.getName();

	        if (result.getStatus() == ITestResult.FAILURE) {

	            String path = web.capture(testName);

	            System.out.println("❌ Test Failed: " + testName);
	            System.out.println("📸 Screenshot saved at: " + path);

	        } else if (result.getStatus() == ITestResult.SUCCESS) {

	            System.out.println("✅ Test Passed: " + testName);

	        } else if (result.getStatus() == ITestResult.SKIP) {

	            System.out.println("⚠️ Test Skipped: " + testName);
	        }
	}
	
	@AfterSuite
	public void updateLocatorPriorities() {
	    LocatorPriorityUpdater.updateExcel(ConstantData.webElementExcelPath);
	}
	
}
