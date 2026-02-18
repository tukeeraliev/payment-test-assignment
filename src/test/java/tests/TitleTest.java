package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TitleTest {

    @Test
    void testTitleInChrome() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://playwright.dev/");
        assertEquals("Fast and reliable end-to-end testing for modern web apps | Playwright", driver.getTitle());
        driver.quit();
    }

    @Test
    void testTitleInFirefox() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://playwright.dev/");
        assertEquals("Fast and reliable end-to-end testing for modern web apps | Playwright", driver.getTitle());
        driver.quit();
    }
}
