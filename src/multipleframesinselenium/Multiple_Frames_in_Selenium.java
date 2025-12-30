package multipleframesinselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import reusabilityscnreenshots.Reusabilty_Scnreenshots;
import utility.helper;

public class Multiple_Frames_in_Selenium {
	public WebDriver driver;

	@Test
	public void Frames() throws Exception {
		driver = helper.startBrowser("Chrome");
		driver.navigate().to("file:///D:/OneDrive%20-%20Coforge%20Limited/Desktop/test.html");
		Thread.sleep(5000);
		Reusabilty_Scnreenshots.capturedscreenshots(driver, "1. Launch Application");

		int totalnoofframes = driver.findElements(By.tagName("iframe")).size();
		System.out.println("number of frames:" + totalnoofframes);

		driver.switchTo().frame("EasyCalculation");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		//driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("9740673180");
		driver.findElement(By.id("log_password")).sendKeys("raghuBN@123");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusabilty_Scnreenshots.capturedscreenshots(driver, "2. Launch Application");

		driver.navigate().to("file:///D:/OneDrive%20-%20Coforge%20Limited/Desktop/test.html");
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/a")).click();

		driver.navigate().to("https://www.selenium.dev/");
		driver.findElement(By.xpath("//span[normalize-space()='Documentation']")).click();

		Thread.sleep(5000);
		driver.navigate().to("file:///D:/OneDrive%20-%20Coforge%20Limited/Desktop/test.html");

		driver.switchTo().frame("SauceLabs");
		driver.navigate().to("https://www.saucedemo.com/");
		driver.findElement(By.xpath("/html/body")).click();
		Thread.sleep(5000);

		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret-sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		Reusabilty_Scnreenshots.capturedscreenshots(driver, "2. Close Application");

		driver.quit();

	}

}
