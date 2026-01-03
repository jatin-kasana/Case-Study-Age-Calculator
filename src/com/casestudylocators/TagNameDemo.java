package com.casestudylocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameDemo {

	public static void main(String[] args) throws Exception{
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium-Programs\\Case Study for ID, Name, Xpath\\Chrome Web Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hollandandbarrett.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div[2]/div/div/button[2]")).click();
		
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		for(WebElement ele : allLinks) {
			System.out.println(ele.isDisplayed());
			System.out.println(ele.isEnabled());
			System.out.println(ele.getAttribute("href"));
			System.out.println(ele.getAttribute("img"));
		}
		//Click on 4th Line 
		WebElement ele = allLinks.get(3);
		ele.click(); 

	}

}

