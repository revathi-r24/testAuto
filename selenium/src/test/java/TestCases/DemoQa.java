package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoQa {
	WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DemoQa d = new DemoQa();
		d.setupBrowser("Chrome");
		d.lauchURL("https://demoqa.com/radio-button");
		d.radiobutton();

	}
	public void radiobutton() {
		//By xpath
		WebElement	rdbtn=driver.findElement(By.xpath("//label[@for='yesRadio']"));
	
	rdbtn.click();
	}
public void lauchURL(String url) {

		
		driver.get(url);	
		System.out.println("URL LOADED");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		System.out.println("URL Configured");	
	}
	public void setupBrowser(String browser) {
		
		System.out.println("Setupbrowser function invoked 1st");
		if (browser.equals("Chrome")) {
			
			driver=new ChromeDriver();
		}
		
		else if (browser.equals("Firefox"))
		{
			driver=new FirefoxDriver();
			
		}
		else if (browser.equals("Edge"))
		{
			driver=new EdgeDriver();
			
		}
		else
		{
			System.out.println("Invalid ");
		}
		
		
	}

}
