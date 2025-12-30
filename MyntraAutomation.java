package seleniumAutomation;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MyntraAutomation {

    public static void main(String[] args) throws InterruptedException {

    	System.setProperty("webdriver.chrome.driver", "D:\\Softwares\\chromedriver-win64bit\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        driver.get("https://www.myntra.com/");
        Thread.sleep(2000);
        
        //Click on search box and type shirt
        WebElement searchField = driver.findElement(By.xpath("//input[@class='desktop-searchBar']"));
        searchField.sendKeys("shirt");

        Thread.sleep(2000);

        // Click on 7th item
        List<WebElement> AutoSuggestion = driver.findElements(By.xpath("//ul[@class='desktop-group']/li"));

        AutoSuggestion.get(6).click();    // Here index start from 0

        // switch to child window
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }

        // Click on product from the window
        driver.findElement(By.xpath("(//li[@class='product-base'])[1]")).click();

        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }

        // click on size and select the size
        WebElement SelectSize = driver.findElement(By.xpath("//div[contains(@class,'size-buttons')]/div[1]"));
        SelectSize.click();
        Thread.sleep(2000);

        // Click on Add to Bag feature 
        driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();

        Thread.sleep(2000);

        // Click on Bag at the right corner
        driver.findElement(By.xpath("//span[text()='Bag']")).click();
        Thread.sleep(2000);

        // Click Remove option from the bag
        driver.findElement(By.xpath("//button[text()='REMOVE']")).click();
        Thread.sleep(2000);

        // Click on remove and remove the product
        driver.findElement(By.xpath("//button[text()='REMOVE']")).click();

        Thread.sleep(3000);

        //driver.quit();
    }
}

