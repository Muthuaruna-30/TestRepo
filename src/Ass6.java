import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ass6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.id("checkBoxOption3")).click();
	String selectedoption=(driver.findElement(By.xpath("//*[@id='checkbox-example']/fieldset/label[3]")).getText());
	
	WebElement dropdown=driver.findElement(By.id("dropdown-class-example"));
	Select s=new Select(dropdown);
	s.selectByVisibleText(selectedoption);
	
	driver.findElement(By.name("enter-name")).sendKeys(selectedoption);
	driver.findElement(By.id("alertbtn")).click();
	
	String text=driver.switchTo().alert().getText();
	
	if(text.contains(selectedoption))
	{
	System.out.println("Alert message sucess");

	}
	else
	{
		System.out.println("Wrong alert message");

}
	}
}
