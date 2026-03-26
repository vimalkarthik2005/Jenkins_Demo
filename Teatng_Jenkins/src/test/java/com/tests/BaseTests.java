package com.tests;
import org.openqa.selenium.WebDriver;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.pages.DashboardPage;
import com.pages.LoginPage;

public class BaseTests {
	public static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
	
	public WebDriver getDriver() {
		return driver.get();
	}
	
	@BeforeMethod
	public void setup() {
		WebDriver localDriver=new ChromeDriver();
		localDriver.manage().window().maximize();
		localDriver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		localDriver.get("https://opensource-demo.orangehrmlive.com/");
		driver.set(localDriver);
	}
	
	@AfterMethod
    public void close() {
        getDriver().quit();
    }
}
	
	

