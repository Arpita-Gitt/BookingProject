
package com.bot.booking;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.booking.com");

        Thread.sleep(3000);

        // Enter Delhi
        driver.findElement(By.name("ss")).sendKeys("Delhi");

        Thread.sleep(2000);

        // Select suggestion
        driver.findElement(By.xpath("(//li[@role='option'])[1]")).click();

        // Open calendar
        driver.findElement(By.xpath("//button[contains(@data-testid,'date-display')]")).click();

        Thread.sleep(2000);

        // Select dates
        driver.findElement(By.xpath("//span[@data-date='2026-06-24']")).click();
        driver.findElement(By.xpath("//span[@data-date='2026-06-25']")).click();

        // Open guests
        driver.findElement(By.xpath("//button[@data-testid='occupancy-config']")).click();

        Thread.sleep(2000);

        // Increase adult
        driver.findElement(By.xpath("//button[@aria-label='Increase number of Adults']")).click();

        // Click search
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(5000);

        driver.quit();
    }
}