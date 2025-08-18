package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multiselect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
//        driver.manage().window().maximize();

        driver.get("https://demoqa.com/select-menu");

        // Locate the multi-select element
        WebElement multiSelectElement = driver.findElement(By.id("cars"));

        // Create Select object
        Select select = new Select(multiSelectElement);

        // Check if it allows multiple selection
        if (select.isMultiple()) {
            // Select multiple options
            select.selectByVisibleText("Volvo");
            System.out.println("Reached volvo");
            select.selectByVisibleText("Opel");
            System.out.println("Reached opel");
            // You can also select by index or value
            // select.selectByIndex(2); // BMW
            // select.selectByValue("saab");

             //Deselect example (optional)
             select.deselectAll();
             System.out.println("deselected");
             select.selectByIndex(0);
             System.out.println("selected 1st");
             
        }

}
}

