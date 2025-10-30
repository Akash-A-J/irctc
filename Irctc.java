package org.ickerala.irctc;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Irctc {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.irctctourism.com/");
		String parentid=driver.getWindowHandle();
		WebElement bus=driver.findElement(By.xpath("//a[@title='Bus Tickets']"));
		bus.click();
		Set<String> handles=driver.getWindowHandles();
		for(String t:handles) {
			if(!t.equals(parentid)) {
				driver.switchTo().window(t);
				WebElement dep=driver.findElement(By.name("departFrom"));
				dep.sendKeys("Kollam");
				WebElement ar=driver.findElement(By.name("goingTo"));
				ar.sendKeys("Kochi");
			}
		}
//		WebElement dep=driver.findElement(By.name("departFrom"));
//		dep.sendKeys("Kollam");
//		WebElement ar=driver.findElement(By.name("goingTo"));
//		ar.sendKeys("Kochi");
		
	}

}
