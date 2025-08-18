package TestCases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Buttons {
	
		public static void main(String[] args) throws IOException {
			// TODO Auto-generated method stub
			WebDriver driver = new ChromeDriver();
			driver.get("https://demoqa.com/buttons");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
			
			//Screenshot
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			 FileUtils.copyFile(screenshot, new File("screenshot1.png"));
			 System.out.println("Screenshot");
			 
			 
			Actions actions = new Actions(driver);
			// Example 1: Hover over an element
			System.out.println();
		        WebElement elementToHover = driver.findElement(By.xpath("//button[text()='Click Me']"));
		       actions.moveToElement(elementToHover).perform();
		       System.out.println("Mouse hover");

		        // Example 2: Right-click (context click)
		        WebElement rightClickButton = driver.findElement(By.id("rightClickBtn"));
		      actions.contextClick(rightClickButton).perform();
		      System.out.println("Right click");

		        // Example 3: Double-click
		        WebElement doubleClickButton = driver.findElement(By.id(""));
		        
		}

	}

