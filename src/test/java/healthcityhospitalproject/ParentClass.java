package healthcityhospitalproject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;

import org.testng.annotations.BeforeClass;

import org.testng.annotations.Parameters;

public class ParentClass {
	
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeClass
	
	public void setUpBrowser(String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }  else {
            throw new IllegalArgumentException("Browser not supported");
        }
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://healthcityhospital.pythonanywhere.com");
		driver.manage().window().maximize();
		String title=driver.getTitle();
		System.out.println(" Welcome to "+title+" Hospital..!");
		
	}
	
	@AfterClass
	public void quitBrowser() {
		
		driver.quit();
		System.out.println("Automation Completed Successfully");
		
	}

}
