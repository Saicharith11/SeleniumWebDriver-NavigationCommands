package com.NavigateCommands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NavigationMethods {
	
	WebDriver driver;
	String baseurl = "https://practicetestautomation.com/practice-test-login/";
	String baseBackurl = "https://www.google.com/";
	String BaseNavurl = "https://www.ajio.com/";
	
	@Test(priority = 0) // run ootion her ethen only that block runs
	public void NavigateDemo() { 
		driver = new ChromeDriver();
		driver.navigate().to(baseurl);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		driver.quit();
	}
	
	@Test(priority = 1)
	public void NavigateBackDemo() {
		driver = new ChromeDriver();
		driver.get(baseurl);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String Title = driver.getTitle();
		System.out.println(Title);
		
		driver.navigate().to(BaseNavurl);
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.navigate().back();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		
		driver.quit();
		
	}
	
	@Test(priority = 2)
	public void RefreshDemo() throws Exception {
		driver = new ChromeDriver();
		driver.get(baseBackurl);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String Title = driver.getTitle();
		System.out.println(Title);
		
		
		Thread.sleep(5000);
		driver.navigate().refresh();
		String title = driver.getTitle();
		System.out.println(title);
		
		driver.navigate().refresh();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		
		driver.quit();
		
	}
	
	
	@Test(priority = 3)
	public void NavigateForward() {
		driver = new ChromeDriver();
		driver.get(baseBackurl);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String Title = driver.getTitle();
		System.out.println(Title);
		
		driver.navigate().to(BaseNavurl);
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.navigate().back();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.navigate().refresh();
		
		driver.navigate().forward();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		
		driver.quit();
		
	}
}
