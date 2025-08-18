package TestCases;


import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Facebook {
	static WebDriver driver;
	
	
	
	
	public static void main(String args[]) throws IOException {
		
	   BaseClass b1 = new BaseClass(driver);//base class object
		b1.setupBrowser("Chrome");
		b1.loadconfig();
		String fburl=b1.prop.getProperty("fburl");		
		b1.driver.get(fburl);
		Facebook f = new Facebook();//current class object
		f.login(b1.driver);
		
	}
	
	public void login(WebDriver driver1) {
		//locator by id
		//WebElement txtusername= driver1.findElement(By.id("email"));
		//locator by name
	//WebElement	txtusername=driver1.findElement(By.name("email"));
	
	
	//locator by linkedtext
//		WebElement	lnfrgtpswd=driver1.findElement(By.linkText("Forgotten account?"));
//		//locator partiallinkedtext
//		WebElement	partfrgtpswd=driver1.findElement(By.partialLinkText("Forgotten"));
//		//locator by class name
//		WebElement	txtusername=driver1.findElement(By.className("inputtext"));
//		txtusername.sendKeys("revathykrishnan93@gmail.com");
//		WebElement txtpassword=driver1.findElement(By.id("pass"));
//		txtpassword.sendKeys("Inika@123#");
//		WebElement loginbtn=driver1.findElement(By.id("loginbutton"));
//		loginbtn.click();
		
		
		//By css selector
		//1 By id
//	WebElement	txtusername=driver1.findElement(By.cssSelector("#email"));
//	txtusername.sendKeys("test@gmail.com");
//	
	//2 classname
//	WebElement	txtusername=driver1.findElement(By.cssSelector("inputtext _55r1"));
//	txtusername.sendKeys("test@gmail.com");
	
	
	//By xpath
	WebElement	txtusername=driver1.findElement(By.xpath("//input[@id='email']"));
txtusername.sendKeys("test@gmail.com");
	
//button[text()='Log in']
//
//
//WebElement loginbtn=driver1.findElement(By.xpath("//button[text()='Log in']"));
//loginbtn.click();
WebElement loginbtn=driver1.findElement(By.xpath("//div[@id='loginform']/div/button[@id='loginbutton']"));
loginbtn.click();

	}
	//div[@class='_xkt']/button
	

}
