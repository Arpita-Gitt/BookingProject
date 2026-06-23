

package test;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.BookingPage;

public class BookingTest extends BaseTest {

    @Test
    public void testBooking() throws InterruptedException {

        setup();

        BookingPage page = new BookingPage(driver);

        page.selectCity(prop.getProperty("city"));
        page.selectDates();   // ✅ no parameter now
        page.selectAdults();
        page.clickSearch();
        page.scroll();

        
    }
}





