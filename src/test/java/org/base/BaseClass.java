package org.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	static WebDriver driver;
	
	public static void loadDriver() {
		driver = new ChromeDriver();
	}
	public static void launchURL(String url, long seconds ) {
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}
	public static WebElement findName(String name) {
		return driver.findElement(By.name(name));
	}
	public static WebElement findId(String id) {
		return driver.findElement(By.id(id));
	}
	public static WebElement findXpath(String Xpath) {
		return driver.findElement(By.xpath(Xpath));
	}
	public static void sendKeys(WebElement name, String username) {
		name.sendKeys(username);
	}
	public static void clickBtn(WebElement btn) {
		btn.click();
	}
	public static WebElement FindButton(String text) {
		return driver.findElement(By.xpath(text));
		
	}
	public static void quit() {
		driver.quit();
	}
}