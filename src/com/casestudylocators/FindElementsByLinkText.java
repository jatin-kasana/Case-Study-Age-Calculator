package com.casestudylocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class FindElementsByLinkText {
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
	public void findElementById() throws Exception {
		driver.navigate().to("https://www.hollandandbarrett.com");
		Thread.sleep(10000);
		
		//full xpath = /html/body/div[3]/div[2]/div/div/div[2]/div/div/button[2]
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div[2]/div/div/button[2]")).click();
		driver.findElement(By.linkText("Vitamins & Supplements")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int linkCount  = links.size();
		Total = Total + links.size();
		System.out.println("Number of Links:" + linkCount);
		
		for(int i = 1; i < links.size(); ++i) {
			System.out.println(links.get(i).getText());
		}
	}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	
	}
}
