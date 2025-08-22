import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.LinkedList;
import java.util.List;

public class MyFirstTestCase {
    public static void main(String[] args) {
        //ChromeDriver driver = new ChromeDriver();
        // Lounch a browser()
        WebDriver driver = new ChromeDriver();
        //open an url
       driver.get("https://www.demoblaze.com/index.html");
      /* WebElement element = driver.findElement(By.name("search"));
        element.sendKeys("MacBook");
        driver.findElement(By.name("search")).sendKeys("MacBook");

       */
//boolean b= driver.findElement(By.id("logo")).isDisplayed();
//System.out.println(b);
        // validation of the title
       /* String title = driver.getTitle();
        if(title.equals("Google"))
        {
            System.out.println("Title is Google");
        }
        else
        {
            System.out.println("Title is not Google");
        }
        //close browser
       // driver.close();
*/
/*List<WebElement> headerLink=driver.findElements(By.tagName("img"));
System.out.println(headerLink.size());
List<WebElement> link=driver.findElements(By.tagName("a"));
System.out.println(link.size());
driver.findElement(By.linkText("contact")).click(); */
driver.manage().window().maximize();
driver.findElement(By.cssSelector("#input.search-box-text")).sendKeys("");
    }
}
