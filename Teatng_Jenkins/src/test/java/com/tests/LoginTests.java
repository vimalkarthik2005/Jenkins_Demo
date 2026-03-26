package com.tests;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import com.pages.LoginPage;
import com.utilities.DPExcel;

public class LoginTests extends BaseTests {
    @Test(description = "Verify Login Page Title")
    public void verifyLoginPage() {
    	LoginPage objLogin = new LoginPage(getDriver());
    	objLogin.verifyPageTitle();
    }

    
    @Test(
        dataProvider = "excelData",
        dataProviderClass = DPExcel.class,
        description = "Login Test with multiple credentials from Excel"
    )
    public void loginTest(String username, String password) {

        LoginPage objLogin = new LoginPage(getDriver());
        objLogin.login(username, password);
        if (username.equalsIgnoreCase("Admin")) {
            objLogin.verifyDashboard();

        } else {
            objLogin.verifyErrorMessage();
        }
    }
}