package demo.wrappers;

import java.sql.Driver;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Wrappers {

    /*
     * Write your selenium wrappers here
     */

    public static void navigate(WebDriver driver, String URL) {
        try {
            driver.get(URL);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void explicitWait(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(locator));

    }

    public static void type(WebDriver driver, By locator, String Text) {
        try {
            WebElement el = driver.findElement(locator);
            el.clear();
            el.sendKeys(Text);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void click(WebDriver driver, String text) {
        try {
            WebElement el = driver.findElement(By.xpath("//span[text()='"+text+"']"));
        el.click(); 
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public static void salutionSelection(WebDriver driver, By locator){
        try {
            WebElement el = driver.findElement(locator);
            el.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void scrollIntoView(WebDriver driver, By locator) {
        WebElement el = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", el);
    }


    public static String sendDate(WebDriver driver, By locator){
        LocalDateTime currentDate = LocalDateTime.now().minusDays(7);
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String date = currentDate.format(dateFormat);
        driver.findElement(locator).sendKeys(date);
        return date;
    }

}
