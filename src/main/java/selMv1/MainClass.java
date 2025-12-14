package selMv1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MainClass {
	public WebDriver driver;
	
	@Test
	public void web1() {
		driver.get("https://www.amazon.in/");
		
	}
	@Test
	public void web2() {
		driver.get(" https://www.myntra.com/");
	}
	
	@Test
	public void web3() {
		driver.get("https://www.flipkart.com/");
	}
	
	@BeforeMethod
	public void methed1() {
		driver = new ChromeDriver();
		
		
	}
	@AfterMethod
	public void method2() {
		driver.close();
	}

}
