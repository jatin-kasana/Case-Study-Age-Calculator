package com.casestudylocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class PartialLinkDemo {
	WebDriver driver;
	int Total = 0;
	
	@BeforeTest
	public void SetUp() {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium-Programs\\Case Study for ID, Name, Xpath\\Chrome Web Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.hollandandbarrett.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void linkTest() throws Exception {
//		driver.navigate().to("https://www.hollandandbarrett.com");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div[2]/div/div/button[2]")).click();
		driver.findElement(By.partialLinkText("Vitamins")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int noLinks  = links.size();
		System.out.println("Number of Links in Hollandandbarrett Application: " + noLinks);
		
		for(int i = 1; i < links.size(); ++i) {
			System.out.println(links.get(i).getText());
			
			String str = links.get(i).getText();
			String str1 = "Vitamins";
			if(str == str1) {
				driver.findElement(By.linkText("Vitamins")).click();
			}
		}
	}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	
	}
}
