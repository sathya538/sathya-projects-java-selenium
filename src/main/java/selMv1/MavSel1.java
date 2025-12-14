package selMv1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MavSel1 {
	

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
//		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		

		
		//driver.get("https://www.google.com");
		
		
		driver.findElement(By.xpath("//a[text() = 'Create new account']")).click();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='reg_passwd__']")));
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Sathya");
		driver.findElement(By.xpath("//input[@name = 'lastname']")).sendKeys("Dasam");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[text() ='Male']")));
		
		driver.findElement(By.xpath("//label[text() ='Male']")).click();
		driver.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("dasampavantejanaidu@gmail.com");
		driver.findElement(By.xpath("//input[@name='reg_passwd__']")).sendKeys("Sathya143#");	
		WebElement  day  = driver.findElement(By.xpath("//select[@aria-label='Day']"));
		WebElement month = driver.findElement(By.xpath("//select[@aria-label='Month']"));
		WebElement year = driver.findElement(By.xpath("//select[@aria-label='Year']"));
		
		Select selectday = new Select(day); 
		selectday.selectByIndex(0);
		
		Select selectmonth = new Select(month);
		
		selectmonth.selectByVisibleText("Oct");
		
		Select selectyear = new Select(year);
		selectyear.selectByValue("2001");
		
		driver.findElement(By.xpath("//button[@name='websubmit']")).click();

	}

}
