package repo.Pages;

import java.util.Map;

import utilitiesLib.ConstantData;
import utilitiesLib.LocatorUtilities;

public class DashboardPage {
	
	String xlFilePath=ConstantData.webElementExcelPath;
	String sheetName="DashboardPage";

	public Map<String, Object> dashboardHeading()
	{
		return LocatorUtilities.getElementLocators(xlFilePath, sheetName, "Dashboard", "Heading");
		
	}
	
}
