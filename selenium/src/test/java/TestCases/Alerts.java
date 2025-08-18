package TestCases;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/alerts");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
        
        
        // 1. Simple Alert
        driver.findElement(By.id("alertButton")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
        Alert alert1 = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert1.getText());
        alert1.accept();
        System.out.println("Alert 1");
        
     // 2 Confirm Alert
        driver.findElement(By.id("confirmButton")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
        Alert alert3 = driver.switchTo().alert();
        System.out.println("Confirm Alert Text: " + alert3.getText());
        alert3.dismiss(); // or alert3.accept()
        System.out.println("Alert 2");
        
        // 3. Prompt Alert (Input Text)
        
        driver.findElement(By.id("promtButton")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
        Alert alert4 = driver.switchTo().alert();
        System.out.println("Prompt Alert Text: " + alert4.getText());
        alert4.sendKeys("Shiny");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
        alert4.accept();
        System.out.println("Alert 3");
	}

}
