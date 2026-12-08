package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Comparator;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void sendKeys(WebDriver driver, By locator, String Text){
        WebElement el = driver.findElement(locator);
        el.clear();
        el.sendKeys(Text);
        el.sendKeys(Keys.ENTER);
    }

    public static void explicitWait(WebDriver driver, By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void click(WebDriver driver, By locator){
        WebElement el = driver.findElement(locator);
        el.click();
    }

    public static int  ratingCount(WebDriver driver, By locator){
        List<WebElement> ratingList = driver.findElements(locator);
        ArrayList<Double> rating = new ArrayList<>();
        int count = 0;
        for(WebElement el : ratingList){
            String ratingText = el.getText();
            Double ratingNo = Double.valueOf(ratingText);
            rating.add(ratingNo);
        }
        for(double a : rating){
            if(a<=4.0){
                count++;
            }
        }
        System.out.println("The count of washing machine with <=4.0 ratings is "+count);
        return count;
    }

    public static void discount(WebDriver driver, By locator1, By locator2, int discount){
        List<WebElement> discountList = driver.findElements(locator1);
                
        Map<String, Integer> result = new LinkedHashMap<>();

        for(WebElement ele : discountList){
            String digits = ele.getText().replaceAll("[^0-9]", "");
            int digit = Integer.parseInt(digits);
            
            if(digit>discount){
                WebElement titleElement = ele.findElement(locator2);
                result.put(titleElement.getText(), digit);
            }
        }

        for (Map.Entry<String, Integer> en : result.entrySet()) {
            String key = en.getKey();
            int val = en.getValue();

            System.out.println(key +" "+val+"% Off" );
            
        }
        
    }

    public static void review(WebDriver driver, By locator1, By locator2, By locator3){
        List<WebElement> reviewElement = driver.findElements(locator1);
        List<Integer> reviewCount = new LinkedList<>();
        for(WebElement el : reviewElement){
            String count = el.getText().replaceAll("[^0-9]", "");
           reviewCount.add(Integer.valueOf(count));
            //reviewCount.add(Integer.parseInt(count));
        }

         List<Integer> sortedCount = new ArrayList<>(reviewCount);
        Collections.sort(sortedCount, Collections.reverseOrder());

         Set<Integer> used = new HashSet<>();  

         for (int i = 0; i < Math.min(5, sortedCount.size()); i++) {
        int target = sortedCount.get(i);

        for (int j = 0; j < reviewCount.size(); j++) {
            if (reviewCount.get(j) == target && !used.contains(j)) {
                used.add(j);

                WebElement titleElement = reviewElement.get(j).findElement(locator2);
                String title = titleElement.getText();
                WebElement imgURl = reviewElement.get(j).findElement(locator3);
                String imgurlString = imgURl.getAttribute("src");

                System.out.println("The Title of product " + (i + 1) + " is " + title);
                System.out.println("The url of product " + (i + 1) + " is " + imgurlString);
                break;
            }
        }
     }



    }


    public static void scroll(WebDriver driver){
        //WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        //js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("window.scrollBy(arguments[0], arguments[1]);", 0, 500);
    }





}
