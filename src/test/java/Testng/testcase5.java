package Testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class testcase5 {
	
WebDriver wb= new ChromeDriver();
	
	@Test
	public void m1() {
		wb.get("https://testautomationpractice.blogspot.com/");
	}
	@Test 
	void m2() {
		boolean s=wb.findElement(By.xpath("//*[@name=\"Wikipedia1_wikipedia-search-form\"]")).isDisplayed();
		System.out.println(s);
		
	}
	@Test 	
	void m3() {
		wb.findElement(By.xpath("//*[@id=\"Wikipedia1_wikipedia-search-form\"]/div/span[1]/a/img")).click();
	}

}


