import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ass83 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");	
		String input= "United Kingdom (UK)";
		 driver.findElement(By.id("autocomplete")).sendKeys("united");
		 Thread.sleep(2000);
		 while (true) {
			driver.findElement(By.id("autocomplete")).sendKeys(Keys.DOWN);
			String Value= driver.findElement(By.id("autocomplete")).getAttribute("value");
			if(Value.equals(input))
			{
				System.out.println(Value);
				break;
			}
		 }
}}
