package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class Wrappers {

    /*
     * Write your selenium wrappers here
     */

    public static void performClick(WebDriver driver, WebElement el) {

        el.click();
    }

    public static void scrollDown(WebDriver driver, By locator) {
        WebElement el = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", el);
    }

    public static void explicitWait(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void TopSelling(WebDriver driver, By locator) {
        List<WebElement> moviesele = driver.findElements(locator); //(//div[@id='scroll-container']/div)[1]/ytd-grid-movie-renderer
        int moviesListSize = moviesele.size(); //16
        WebElement certification = driver.findElement(By.xpath("((//div[@id='scroll-container']/div)[1]/ytd-grid-movie-renderer)["+moviesListSize+"]/descendant::div[@class='ytBadgeShapeText'][3]"));
        String movieCertification = certification.getText();
        SoftAssert sa = new SoftAssert();
        sa.assertEquals(movieCertification, "A");
        WebElement categoryElement = driver.findElement(By.xpath("((//div[@id='scroll-container']/div)[1]/ytd-grid-movie-renderer)[16]/a/span"));
        String movieCategory = categoryElement.getText();
        sa.assertNotNull(movieCategory, "Movie Category is null");
        sa.assertAll();
    }

    public static void Music(WebDriver driver){

        //WebElement titleElement = driver.findElement(playlist);
        WebElement music = driver.findElement(By.xpath("//span[text()='This year in music']//ancestor::div[@id='dismissible']//ytd-rich-item-renderer[last()]"));
        WebElement titles = music.findElement(By.xpath(".//h3"));
        WebElement counts = music.findElement(By.xpath(".//div[@class='ytBadgeShapeText']"));
        String title = titles.getText();
        //WebElement countElement = driver.findElement(count);
        String[] songsCount = counts.getText().split(" ");
        int song = Integer.parseInt(songsCount[0]);
        System.out.println("The Title of playlist is "+title);
        System.out.println("The count of songs in playlist "+title+" is "+counts.getText());
        SoftAssert sa = new SoftAssert();
        sa.assertTrue(song<=50);
        sa.assertAll();

    }

    public static void liveNews(WebDriver driver){
        List<WebElement> title = driver.findElements(By.xpath("//div[@id='dismissible']/descendant::span[text()='Live Now - News']/ancestor::div[@id='dismissible']/descendant::div[@id='meta']/h3/a/yt-formatted-string"));
        for(WebElement el : title){
            System.out.println("The title of live running news is "+el.getText());
        }
        List<WebElement> count = driver.findElements(By.xpath("//div[@id='dismissible']/descendant::span[text()='Live Now - News']/ancestor::div[@id='dismissible']/descendant::div[@id='metadata-line']/span"));
        int viewSum = 0;
        for(WebElement el : count){
            String countView = el.getText();
             if(countView.contains("k")|| countView.contains("K")){
                  String countNum = countView.replaceAll("[^0-9.]", "").trim();
                  double countInt = Double.parseDouble(countNum);
                  countInt = countInt * 1000;
                  viewSum +=countInt;
             }
             else if(countView.contains("m")|| countView.contains("M")){
                  String countNum = countView.replaceAll("[^0-9.]", "").trim();
                  double countInt = Double.parseDouble(countNum);
                  countInt = countInt * 1000000;
                  viewSum +=countInt;
             }
              else if(countView.contains("b")|| countView.contains("B")){
                  String countNum = countView.replaceAll("[^0-9.]", "").trim();
                  double countInt = Double.parseDouble(countNum);
                  countInt = countInt * 1000000000;
                  viewSum +=countInt;
             }
             else{
                  double countInt = Double.parseDouble(countView);
                  viewSum +=countInt;
             }
             
            
      }
            System.out.println("The total count on Live News is "+viewSum);



    }

}
