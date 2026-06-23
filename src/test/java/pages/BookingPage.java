

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;

public class BookingPage { 

    WebDriver driver;

    public BookingPage(WebDriver driver) {
        this.driver = driver;
    }

    // City select
   
    public void selectCity(String city) throws InterruptedException {
        driver.findElement(By.name("ss")).sendKeys(city);
        Thread.sleep(3000); //  increase
        driver.findElement(By.xpath("(//li[@role='option'])[1]")).click();
        Thread.sleep(2000); // add this ✅
    }

    // FIXED DATE METHOD
 
   
    
    
   
    public void selectDates() {
    	 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;
     
        WebElement calendar = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@data-testid='searchbox-dates-container']")
        ));
        calendar.click();
     
    //    try {
          //  wait.until(ExpectedConditions.visibilityOfElementLocated(
        //            By.xpath("//div[@data-testid='searchbox-datepicker']")
        //    ));
     
           //WebElement checkin = wait.until(ExpectedConditions.elementToBeClickable(
                //   By.xpath("//*[@id='calendar-searchboxdatepicker']/div/div[1]/div/div[2]/table/tbody/tr[1]/td[4]/span")
           //));
           //checkin.click();
     
           //WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(
                  // By.xpath("//*[@id='calendar-searchboxdatepicker']/div/div[1]/div/div[2]/table/tbody/tr[1]/td[5]/span")
          // ));
          //  checkout.click();
     
  //      } catch (Exception e) {
   //         System.out.println("Date selection failed: " + e.getMessage());
   //     }
    }
    
    
    
    // ✅ Adults select
    public void selectAdults() throws InterruptedException {
        driver.findElement(By.xpath("//button[@data-testid='occupancy-config']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class='de576f5064 b46cd7aad7 e26a59bb37 c295306d66 c7a901b0e7 aaf9b6e287 dc8366caa6 e7f2b1a356']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class='de576f5064 b46cd7aad7 d0a01e3d83 c7a901b0e7 f3e59d528f bbf83acb81 d1babacfe0 a9d40b8d51']")).click();
    }

    // ✅ Search click
   
        
            
public void clickSearch() throws InterruptedException {

	driver.findElement(By.xpath("//button[@class='de576f5064 b46cd7aad7 ced67027e5 dda427e6b5 f3e59d528f ca8e0b9533 cfd71fb584 a9d40b8d51']")).click();
    Thread.sleep(2000);


}


public void scroll()throws InterruptedException {

JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("window.scrollBy(0,500)");
 Thread.sleep(2000);
}
}
