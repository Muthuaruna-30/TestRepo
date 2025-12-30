import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ass7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
			
		int  column =driver.findElements(By.cssSelector(".table-display td:nth-child(2)")).size();
      int  Header = driver.findElements(By.cssSelector(".table-display th:nth-child(2)")).size();
	  int Totalcol=column+Header;
	  
	  System.out.println("Number of column in the data table =" +Totalcol);
	 
	WebElement table=  driver.findElement(By.id("product"));
	 int column1=table.findElements(By.tagName("tr")).size();
	 System.out.println(column1);
	 
	 List<WebElement> Rows= table.findElements(By.xpath("//tbody/tr[3]/td"));
	  
	System.out.println(Rows.get(0).getText());
	System.out.println(Rows.get(1).getText());
	System.out.println(Rows.get(2).getText());
		
		

	}

}
