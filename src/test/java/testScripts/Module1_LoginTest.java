package testScripts;

import org.testng.annotations.Test;

import utilitiesLib.BaseTest;

public class Module1_LoginTest extends BaseTest {

	@Test
	public void verifyLoginWithValidData()
	{
		web.launchBrowser("Chrome");
		web.maximizeBrowser();
		web.navigateTo("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		web.verifyDisplayOf(loginPage.loginHeading());
		web.enterInto(loginPage.userNameTextBox(), "Admin");
		web.enterInto(loginPage.passwordTextBox(), "admin123");
		web.clickOn(loginPage.loginButton());
		web.verifyDisplayOf(dashboradPage.dashboardHeading());
		web.quitBrowser();
		
	}
	
	@Test
	public void verifyLoginWithInvalidData()
	{
		web.launchBrowser("Chrome");
		web.maximizeBrowser();
		web.navigateTo("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		web.verifyDisplayOf(loginPage.loginHeading());
		web.enterInto(loginPage.userNameTextBox(), "Admin");
		web.enterInto(loginPage.passwordTextBox(), "admin");
		web.clickOn(loginPage.loginButton());
		web.verifyDisplayOf(loginPage.invalidCredentialsText());
		web.quitBrowser();
		
	}
	
	@Test
	public void verifyLoginWithoutData()
	{
		web.launchBrowser("Chrome");
		web.maximizeBrowser();
		web.navigateTo("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		web.verifyDisplayOf(loginPage.loginHeading());
		web.clickOn(loginPage.loginButton());
		web.verifyDisplayOf(loginPage.userNameRequiredText());
		web.verifyDisplayOf(loginPage.passwordRequiredText());
		web.quitBrowser();
		
	}
}
