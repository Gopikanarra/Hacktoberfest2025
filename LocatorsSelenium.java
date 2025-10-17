 import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocatorsSelenium{
    public static void main(String [] args){
        System.setProperty("webdriver.chrome.driver","C:\\Users\\LENOVO\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver=new ChromeDriver();
        
        
        
//        driver.get("https://id.heroku.com/login");
//        System.out.println(driver.getTitle());
//        System.out.println(driver.getCurrentUrl());
//        List <WebElement> ls=driver.findElements(By.tagName("tr"));
//        for(WebElement ele:ls) {
//        	System.out.println(ele.getText());
//        }
        
//        driver.findElement(By.xpath("//input[contains(@placeholder,")).click();
//        driver.findElement(By.xpath("//a[text()='QA Meetup with Rahul Shetty @Pune - Limited Seats! Book Now!']")).click();
        
        
//        driver.findElement(By.linkText("Sign Up")).click();
//        driver.findElement(By.xpath("(//div[@class='input-group'])[2]//input")).sendKeys("GopikaNarra");
//        driver.findElement(By.xpath("//input[@placeholder='First name']")).sendKeys("Gopika");
//        driver.findElement(By.id("signup-button")).click();
//        driver.findElement(By.xpath("//input[@placeholder='Last name']")).sendKeys("Narra");
//        driver.findElement(By.name("email")).sendKeys("gopikanarra@gmail.com");
//        driver.findElement(By.cssSelector("input[placeholder='Company name']")).sendKeys("Vasireddy Venkatadri Institute Of Technology ");
//        driver.findElement(By.cssSelector("input[placeholder='Company name']")).clear();
//        driver.findElement(By.id("signup-button")).click();
        
// 		  ASSIGNMENT-1
//		  driver.get("https://www.heroku.com/");
//		  driver.findElement(By.linkText("Log in")).click();
driver.findElement(By.xpath("//button[@type='submit']")).click();
driver.findElement(By.xpath("//input[@type='checkbox']")).click();
driver.findElement(By.xpath("a[(@href='https://dashboard.heroku.com')]")).click();
//        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("anjali@gmail.com");
//        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("GopikaNarra");
//        driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
//        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("gopi@gmail.com");

        
//		  ASSIGNMENT-2
//        driver.get("https://id.heroku.com/login");
//        driver.findElement(By.xpath("//input[contains(@id,'email')]")).sendKeys("gopi@gmail.com");
//        driver.findElement(By.xpath("(//div[contains(@class,'form-group')])[2]//input")).sendKeys("passkeyhere");
//        driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
        
//		  ASSIGNMENT-3
//        driver.findElement(By.xpath("(//div[starts-with(@class,'form-group')])[1]//input")).sendKeys("gopi@gmail.com");
//        driver.findElement(By.xpath("(//div[starts-with(@class,'form-group')])[2]//input")).sendKeys("PasskeyGopi");
//        driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
        
//		  ASSIGNMNET-4
        //driver.findElement(By.xpath("//input[@id='password']/following::button[1]")).click();
        
        
        
        // cssSelectors
//        driver.get("https://www.codingninjas.com/");
//        System.out.println(driver.getTitle());
//        System.out.println(driver.getCurrentUrl());
//        List <WebElement> ls=driver.findElements(By.tagName("tr"));
//        for(WebElement ele:ls) {
//        	System.out.println(ele.getText());
//        }
//        driver.findElement(By.cssSelector(" #mat-radio-0-input")).click();//using id 
//        driver.findElement(By.cssSelector("mat-radio-button:nth-of-type(2)")).click();//using className
//        driver.findElement(By.cssSelector("input#mat-radio-3-input")).click();//using id with tag
//        driver.findElement(By.cssSelector("input[type='text']")).sendKeys("gopika");//using type
//        driver.findElement(By.cssSelector("button.zen-base-cta")).click();// using class tagname and classname 
//        driver.findElement(By.cssSelector("button.zen-base-cta.login-button")).click();// multiple classes and more specific (tagname and class)
//        System.out.println(driver.findElement(By.cssSelector(".title")).getText());
//        
//        driver.get("https://ineuron.ai/");
//        System.out.println(driver.getCurrentUrl());
//        System.out.println(driver.getTitle());
//        
//        driver.findElement(By.cssSelector("button[class^='opacity']:nth-of-type(1)")).click();//starts with in cssSelector
//       System.out.println(driver.findElement(By.cssSelector("button[class^='opacity']:nth-of-type(1)")).getText());//verifying the above 


       driver.get("https://www.codingninjas.com/");
       System.out.println(driver.getCurrentUrl());
       System.out.println(driver.getPageSource());
       System.out.println(driver.getWindowHandle());
       System.out.println(driver.getClass());
       driver.findElement(By.cssSelector("li[class*='-item']:nth-of-type(2)")).click();//ends-with using css selector

       
       
        
        
        
        
        
    }
}
