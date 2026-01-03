package com.casestudylocators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


//Count total no of images and links in naukri.com 

public class CountImgLinksNaukri {

	public static void main(String[] args){
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium-Programs\\Case Study for ID, Name, Xpath\\Chrome Web Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.manage().window().maximize();
		
		
		
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links on this page " + allLinks.size());
		
		for(WebElement ele : allLinks) {
			System.out.println(ele.getText());
			System.out.println(ele.isDisplayed());
			System.out.println(ele.isEnabled());
			System.out.println(ele.getAttribute("href"));
		}
		
		List<WebElement> allImages = driver.findElements(By.tagName("img"));
		System.out.println("Total images on this page " + allImages.size());
		
		for(WebElement ele : allImages) {
			System.out.println(ele.getAttribute("src"));
		}


	}

}

