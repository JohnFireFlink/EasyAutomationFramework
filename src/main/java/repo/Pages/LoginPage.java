package repo.Pages;

import java.util.Map;

import utilitiesLib.ConstantData;
import utilitiesLib.LocatorUtilities;

public class LoginPage {
	
	String xlFilePath=ConstantData.webElementExcelPath;
	String sheetName="LoginPage";

	public Map<String, Object> loginHeading()
	{
		return LocatorUtilities.getElementLocators(xlFilePath, sheetName, "Login", "Heading");
		
	}
	
	public Map<String, Object> userNameTextBox()
	{
		return LocatorUtilities.getElementLocators(xlFilePath, sheetName, "Username", "TextBox");
		
	}
	
	public Map<String, Object> passwordTextBox()
	{
		return LocatorUtilities.getElementLocators(xlFilePath, sheetName, "Password", "TextBox");
		
	}
	
	public Map<String, Object> loginButton()
	{
		return LocatorUtilities.getElementLocators(xlFilePath, sheetName, "Login", "Button");
		
	}
	
	public Map<String, Object> invalidCredentialsText()
	{
		return LocatorUtilities.getElementLocators(xlFilePath, sheetName, "Invalid Credentials", "Text");
		
	}
	
	public Map<String, Object> userNameRequiredText()
	{
		return LocatorUtilities.getElementLocators(xlFilePath, sheetName, "Username Required", "Text");
		
	}
	
	public Map<String, Object> passwordRequiredText()
	{
		return LocatorUtilities.getElementLocators(xlFilePath, sheetName, "Password Required", "Text");
		
	}
}
