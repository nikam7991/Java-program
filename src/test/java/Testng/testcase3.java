package Testng;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class testcase3 {
	
	WebDriver wb ;
	@Test (priority=1)
	@Parameters({"browser"})	
	void test1(String br) throws InterruptedException {
		
		switch (br){
		case "chrome":wb=new ChromeDriver();break;
		case"Edge":wb=new EdgeDriver();break;
		default :System.out.println("invalid data");return;
		}
		
		wb.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		wb.manage().window().maximize();
		Thread.sleep(2000);
		
	}
	
	@Test(priority=2)
	void Test2() {
		wb.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("denny");
		wb.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("123456");
		
	}
	
	@Test(priority=3,dependsOnMethods="Test2")
	void Test3() {
		boolean s=wb.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).isDisplayed();
		assertEquals(s, true);
		assertTrue(true);
	}
	
	@Test(priority=4,dependsOnMethods="Test3")
	void Test4() {
		wb.quit();
	}
	
	

}
