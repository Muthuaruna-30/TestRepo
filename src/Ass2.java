import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Ass2 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.cssSelector("input[name='name']:nth-child(1)")).sendKeys("Muthuaruna");
		driver.findElement(By.cssSelector("input[name='email']")).sendKeys("muthuaruna30102000@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("Aruna*1143");
		driver.findElement(By.id("exampleCheck1")).click();
		WebElement Staticdropdown=driver.findElement(By.id("exampleFormControlSelect1"));
		Select dropdown=new Select(Staticdropdown);
		dropdown.selectByIndex(1);
		driver.findElement(By.id("inlineRadio1")).click();
		driver.findElement(By.name("bday")).sendKeys("30/10/2000");
		driver.findElement(By.className("btn-success")).click();
		int a=5;
		System.out.println(driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText());	
	}
}
