package TestCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;




public class BaseClass {
	static WebDriver driver;
	Properties prop;
	BaseClass(WebDriver driver){
	this.driver=driver;	
	}
	public static void main(String[] args) throws IOException {
		
	
	BaseClass b = new BaseClass(driver);
	b.setupBrowser("Chrome");
	b.loadconfig();
	
	String baseUrl=b.prop.getProperty("baseurl");		
	driver.get(baseUrl);
	b.getPage();
	//b.lauchURL("https://www.google.com");	
	b.logout();

	
	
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
	public void logout() {
		
		driver.close();//to close
		System.out.println("URL closed");
		driver.quit();//to quit
		System.out.println("URL Quit");
	}
	public void loadconfig() throws IOException {
		try {
			prop=new Properties();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String filePath=System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
		FileInputStream fc=new FileInputStream(filePath);
		prop.load(fc);
		System.out.println("Page loaded");
	}
	public void getPage() {
		
		System.out.println("Page source" +driver.getPageSource());
		System.out.println("Title "+driver.getTitle());
		System.out.println("Current url "+driver.getCurrentUrl());
		
	}
	


}
