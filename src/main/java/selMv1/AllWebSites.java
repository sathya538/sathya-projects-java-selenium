package selMv1;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//public static void main(String[] args) {
////AllWebSites.myntra();
//		
	//AllWebSites.amazon();
//		
//	 AllWebSites.flipkart();
//
//	}
public class AllWebSites {
	public static List<String> list1 = new ArrayList<>();
	public static void amazon() throws InterruptedException {
		WebDriver driver2 = new ChromeDriver();
		Thread.sleep(20);
		driver2.get("https://www.amazon.in/");
		driver2.manage().window().maximize();

		List<WebElement> categoryList2 = driver2.findElements(By.xpath("//div[@id='nav-main']/div"));

		for (int k = 0; k < categoryList2.size(); k++) {
			WebElement element = categoryList2.get(k);
			 String p = element.getText();
				list1.add(p);
		}
	}

	
}


//	public static void myntra() {
//		WebDriver driver = new ChromeDriver();
//
//		driver.get(" https://www.myntra.com/");
//
//		driver.manage().window().maximize();
//
//		List<WebElement> categoryList = driver.findElements(By.xpath("//div[@class = 'desktop-navLinks']/div"));
//
//		for (int i = 0; i < categoryList.size(); i++) {
//			WebElement element = categoryList.get(i);
//			String y = element.getText();
//			System.out.println(y);
//		}
//
//	}
//
//	public static void flipkart() {
//		WebDriver driver1 = new ChromeDriver();
//		driver1.get("https://www.flipkart.com/");
//		driver1.manage().window().maximize();
//		List<WebElement> categoryList1 = driver1.findElements(By.xpath("//div[@class='_3sdu8W emupdz']/div/div"));
//		for (int f = 0; f < categoryList1.size(); f++) {
//			WebElement element1 = categoryList1.get(f);
//			String H = element1.getText();
//			System.out.println(H);
//		}
//	}
//
//}
