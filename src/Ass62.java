import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Ass62 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");


		WebElement checkboxElement = driver.findElement(By.id("checkBoxOption2"));

		checkboxElement.click();


		String checkBoxElementValue = checkboxElement.getAttribute("value").trim();


		Select optionSelect = new Select(driver.findElement(By.id("dropdown-class-example")));

		optionSelect.selectByValue(checkBoxElementValue);


		driver.findElement(By.id("name")).sendKeys(checkBoxElementValue);

		driver.findElement(By.id("alertbtn")).click();


		String alertTextString = driver.switchTo().alert().getText();

		String expectedString = "Hello "+ checkBoxElementValue + ", share this practice page and share your knowledge";

		Assert.assertEquals(alertTextString, expectedString);

		driver.switchTo().alert().dismiss();
	}

}
