package base;
import java.io.ByteArrayInputStream;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;


import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class BaseTest {
	private static ThreadLocal<WebDriver> dr = new ThreadLocal<>();
	public static WebDriver getDriver() {
        return dr.get();
    }

public static WebDriver driver;
    public static Properties prop;

    public void setup() throws InterruptedException {

        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");

prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.booking.com");
        Thread.sleep(4000);

        // ✅ URL 
        driver.get(prop.getProperty("url"));

Thread.sleep(3000);

// ✅ Popup close
try {
    driver.findElement(By.xpath("//button[@aria-label='Dismiss sign-in info.']")).click();
} catch (Exception e) {
    // ignore
}


}

    public void tearDown(Scenario scenario) throws InterruptedException{ 
        try {
            if (!scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Screenshot", new ByteArrayInputStream(screenshot));
                Thread.sleep(5000);
            }
        } finally {
        	Thread.sleep(2000);
            getDriver().quit();
        }if (getDriver() != null) {
            try {
                if (!scenario.isFailed()) {
                    byte[] screenshot = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
                    Allure.addAttachment("Screenshot", new ByteArrayInputStream(screenshot));
                    Thread.sleep(5000);
                }
            } finally {
            	Thread.sleep(2000);
                getDriver().quit();
            }
    }
    }
}





