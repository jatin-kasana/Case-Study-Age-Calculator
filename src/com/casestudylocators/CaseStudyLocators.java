package com.casestudylocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CaseStudyLocators {
	WebDriver driver;
	int Total = 0;
	
	@BeforeTest
	public void SetUp() {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium-Programs\\Case Study for ID, Name, Xpath\\Chrome Web Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.easycalculation.com/index.php");
//		driver.manage().window().maximize();
	}
	@Test
	public void CaseStudy() {
		
		driver.findElement(By.xpath("//a[@href='https://www.easycalculation.com/date-day/age-calculator.php'][normalize-space()='Age Calculator']")).click();

		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int linkCount  = links.size();
		Total = Total + links.size();
		System.out.println("Number of Links:" + linkCount);
		
		
		//10 Links
		for(int i = 1; i < 11; ++i) {
			System.out.println(links.get(i).getText());
		}
		
		//5 Images 
		List<WebElement> allImages = driver.findElements(By.tagName("img"));
		System.out.println("Total images on this page " + allImages.size());
		

		for(int i = 0; i < 5; ++i) {
			System.out.println(allImages.get(i).getAttribute("src"));
		}
		
		
		
		driver.findElement(By.id("i21")).sendKeys("21");
		driver.findElement(By.id("i22")).sendKeys("1");
		driver.findElement(By.id("i23")).sendKeys("2004");
	
		driver.findElement(By.name("but")).click();
//		driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[3]/form/table/tbody/tr[10]/td/input[1]")).click();
//		driver.findElement(By.xpath("//input[@name='but']")).click();
		
		String age =  driver.findElement(By.name("val")).getAttribute("value");
		String ageInDays = driver.findElement(By.name("val1")).getAttribute("value");
		String ageInHours = driver.findElement(By.name("val2")).getAttribute("value");
		String ageInMinutes = driver.findElement(By.name("val3")).getAttribute("value");
		System.out.println("Your Age is: " + age);
		System.out.println("Your Age in Days: " + ageInDays);
		System.out.println("Your Age in Hours: " + ageInHours);
		System.out.println("Your Age in Minutes: " +ageInMinutes);
		
		driver.findElement(By.xpath("//input[@value='Reset']")).click();

	}
	
	@AfterTest
	public void teardown() {
		driver.quit();
	
	}
}




