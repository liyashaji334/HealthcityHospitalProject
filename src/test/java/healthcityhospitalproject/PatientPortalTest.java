package healthcityhospitalproject;
import utils.ScreenshotUtils;
import utils.WaitUtils;
import java.io.IOException;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.Assert;

public class PatientPortalTest extends ParentClass{

	@Test(priority=1)
	public void registerWithANewPatient()
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement registerlink=driver.findElement(By.xpath("//a[text()='Register Me']"));
		registerlink.click();
		
		WebElement firstname=driver.findElement(By.name("first_name"));
		firstname.clear();
		firstname.sendKeys("Liya");
		
		WebElement lastname=driver.findElement(By.name("last_name"));
		lastname.clear();
		lastname.sendKeys("Shaji");
		
		WebElement dateofbirth=driver.findElement(By.xpath("//input[@id='id_date_of_birth']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].value='1993-04-12';", dateofbirth);

		WebElement gender=driver.findElement(By.xpath("//select[@id='id_gender']"));
		Select sex=new Select(gender);
		sex.selectByValue("F");
		
		WebElement email=driver.findElement(By.xpath("//input[@id='id_email']"));
		email.sendKeys("liyaolappurackal@gmail.com");
		
		WebElement phoneno=driver.findElement(By.xpath("//input[@id='id_phone_number']"));
		phoneno.sendKeys("8976452310");
		
		WebElement address=driver.findElement(By.xpath("//textarea[@id='id_address']"));
		address.sendKeys("Olappurackal House,Sulthan Bathery");
		
		WebElement previoushistory=driver.findElement(By.xpath("//textarea[@id='id_previous_hospital_history']"));
		previoushistory.sendKeys("Visited Health city hospital in 2024 for backpain treatment");
		
		WebElement medicalreport=driver.findElement(By.xpath("//input[@id='id_medical_report_pdf']"));
		medicalreport.sendKeys("D:\\New folder\\src\\test\\resources\\medical_report.webp");
		
		WebElement profileimage=driver.findElement(By.xpath("//input[@name='profile_image']"));
		profileimage.sendKeys("D:\\New folder\\src\\test\\resources\\liyas.jfif");
		
		WebElement registernow=driver.findElement(By.cssSelector("button[type='submit']"));
		registernow.click();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("login"));
		
		System.out.println("Patient Registered Successfully")	;	
	}
	
	@Test(priority=2)
	public void patientLoginWithValidUsernameAndPassword()
	{
		WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys("liyashaji3");
		
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));	
		password.sendKeys("liya1993");		
		
		WebElement loginbutton=driver.findElement(By.xpath("//button[@type='submit']"));
		loginbutton.click();
		
		WebElement welcomeMsg = driver.findElement(By.xpath("//p[contains(text(),'Welcome to a Professional Health City')]"));
		String actualMsg = welcomeMsg.getText().replace("\n", " ").trim();
		String expectedMsg = "Welcome to a Professional Health City , Liya Shaji";

		Assert.assertEquals(actualMsg, expectedMsg);
		System.out.println("Login successful - Welcome message verified.")	;
	}
	
	@Test(priority=3)
	public void makeAnAppointmentWithDoctor() throws IOException
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement appointment=WaitUtils.waitForVisible(driver,By.xpath("//a[text()='Make an appointment']"));
		appointment.click();
		WebElement doctor = WaitUtils.waitForVisible(driver,By.xpath("//select[@id='doctor']"));
		Select doctorfromlist = new Select(doctor);
		doctorfromlist.selectByValue("3");
		
		driver.navigate().back();
		WebElement appointmentdate = WaitUtils.waitForVisible(driver,By.xpath("//input[@name='appointment_date']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].value='2025-08-26';",appointmentdate); 
		
		WebElement getaslot=WaitUtils.waitForClickable(driver,By.xpath("//button[@name='get_slots']"));
		getaslot.click();
		
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		driver.findElement(By.xpath("//a[text()='Make an appointment']")).click();
			
		WebElement selectslot = WaitUtils.waitForVisible(driver,By.xpath("//select[@name='slot_time']"));
		Select slots=new Select(selectslot);
		List<WebElement> options = slots.getOptions();
		Random random = new Random();
		int randomIndex = 1 + random.nextInt(options.size() - 1); // skip first if "--Select--"
		slots.selectByIndex(randomIndex);
			   
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement bookanappointment = WaitUtils.waitForClickable(driver,By.xpath("//button[@id='cf-submit']"));
		bookanappointment.click();
		WebElement appointmentDetails = driver.findElement(By.xpath("//h3[contains(text(),'Your Upcoming Appointments')]"));
		String detailsText = appointmentDetails.getText();
		Assert.assertTrue(detailsText.contains("Your Upcoming Appointments"));
		System.out.println("Appointment booked successfully");
	}
	
	@Test(priority=4)
	public void clickOnHomeLink() throws InterruptedException
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement home=driver.findElement(By.xpath("//a[text()='Home']"));
		Thread.sleep(1000);
		home.click();
		
	}
	
	@Test(priority=5)
	public void aboutUs() throws InterruptedException
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement aboutus=driver.findElement(By.xpath("//a[text()='About Us']"));
		Thread.sleep(1000);
		aboutus.click();
		
	}
	
	@Test(priority=6)
	public void listOfDoctors() throws InterruptedException
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement doctorslist=driver.findElement(By.xpath("//a[text()='Doctors']"));
		Thread.sleep(1000);
		doctorslist.click();
			}
	
	@Test(priority=7)
	public void contactUs() throws InterruptedException
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement contact=driver.findElement(By.xpath("//a[text()='Contact']"));
		Thread.sleep(1000);
		contact.click();
		
	}
	
	@Test(priority=8)
	public void careerSearch() throws InterruptedException
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement career=driver.findElement(By.xpath("//a[text()='Career']"));
		Thread.sleep(1000);
		career.click();
		
		WebElement vacancy=driver.findElement(By.xpath("//a[text()='check Available Vacancy']"));
		vacancy.click();
		
		driver.navigate().to("https://healthcityhospital.pythonanywhere.com/");
	}
	
	@Test(priority=9)
	public void takeScreenshotOfDoctorsAppointment() throws IOException, InterruptedException
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement appointment=driver.findElement(By.xpath("//a[text()='Make an appointment']"));
		appointment.click();
		Thread.sleep(1000);
		ScreenshotUtils.takeScreenshot(driver, "D:\\New folder\\src\\test\\resources\\appointment_1.png");
	}
	
	@Test(priority=10)
	public void logout() throws IOException, InterruptedException
	{
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement logout=driver.findElement(By.xpath("//a[text()='Logout']"));
		Thread.sleep(1000);
		logout.click();
	}
	@Test(priority=11)
	public void patientLoginWithInvalidCredentials() 
	{
		try {
		
		WaitUtils.waitForInvisibility(driver, By.cssSelector("section.preloader"));
		WebElement login = WaitUtils.waitForClickable(driver,By.xpath("//a[text()='login']"));
		login.click();
		WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys("AnuMathew");
		WebElement password=driver.findElement(By.xpath("//input[@name='password']"));	
		password.sendKeys("Anu@123");		
		WebElement loginbutton=driver.findElement(By.xpath("//button[@type='submit']"));
		loginbutton.click();
		Thread.sleep(2000);
		String usernamevalue=driver.findElement(By.id("username")).getAttribute("value");
		String passwordvalue=driver.findElement(By.id("password")).getAttribute("value");
		if (usernamevalue.isEmpty() && passwordvalue.isEmpty()) {
	        System.out.println("Page refreshed without showing an error message for invalid credentials.");
	    }}
		catch(InterruptedException e){
			e.printStackTrace();
		}
	}
	
	@Test (priority=12)
	
	public void handleForgotPassword() throws IOException
	{
		driver.navigate().to("https://healthcityhospital.pythonanywhere.com/patient/login/");
		
		WebElement forgotpassword=driver.findElement(By.xpath("//a[text()='Forgot Password?']"));
		forgotpassword.click();
	
		WebElement enterusername=driver.findElement(By.xpath("//input[@id='username']"));
		enterusername.sendKeys("manumohan");
		
		WebElement resetlink=driver.findElement(By.xpath("//button[text()=\"Send Reset Link\"]"));
		resetlink.click();
		
		WebElement usernameFieldAfter = WaitUtils.waitForStaleElement(driver, enterusername, By.id("username"), 5);
		if (usernameFieldAfter.getAttribute("value").isEmpty())
		{
				System.out.println("Password reset request submitted (verified by refresh).");
		} 		
		else 
		{
				System.out.println("Password reset did not refresh properly.");
		}
		
		ScreenshotUtils.takeScreenshot(driver, "D:\\New folder\\src\\test\\resources\\screensthot.png");
	}
}
