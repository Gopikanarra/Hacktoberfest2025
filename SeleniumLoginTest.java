package com.demo;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SeleniumLoginTest{
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // we can specify the path of the driver executable file using the webdriver.chrome.driver property or selenium manager will do it automatically
        System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
        // manager will automatically download the driver executable file and set the path

        WebDriver driver= new ChromeDriver();
        //Navigating to a website
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println(driver.getCurrentUrl());
        // System.out.println(driver.getPageSource());
        System.out.println(driver.getTitle());
        // System.out.println(driver.getWindowHandle());
        // System.out.println(driver.getWindowHandles());
        List<WebElement> ls=driver.findElements(By.tagName("tr"));
        for(WebElement l:ls){
            System.out.println(l.getText());
        }
        String ss=driver.findElement(By.tagName("a")).getText();
        System.out.println(ss);

        // using linktext
        // driver.findElement(By.linkText("Courses")).getTagName();
        System.out.println(driver.getTitle());
       // css selectors
       //syntax is driver.findElement(By.cssSelector("<tagname>#<id-value>"))
       driver.findElement(By.cssSelector("input#autocomplete")).sendKeys("gopika");
       driver.findElement(By.cssSelector("input[type='radio']")).click();
       driver.findElement(By.cssSelector("input[value='radio2']")).click();
       //css selector with classname 
       driver.findElement(By.cssSelector("input.radioButton:nth-of-type(1)")).click();
    //   WebElement more=driver.findElement(By.cssSelector("li.dropdown a[href='#']"));
      // we need to implement Actions class to perform mouse hover action
    //   Actions action=new Actions(driver);
    //    action.moveToElement(more).perform();
    //   Actions action=new Actions(driver);
    //    action.moveToElement(more).perform();
    //   driver.findElement(By.cssSelector("ul.dropdown-menu a[href='https://qasummit.org/about-speaker']")).click();
    // actions.moveToElement(moreOption).perform();

// // Then click About us
// driver.findElement(By.cssSelector("ul.dropdown-menu li a[href='https://qasummit.org/about-speaker']")).click();
//driver.findElement(By.cssSelector("input[name$='2']")).click(); 
// ends with
//driver.findElement(By.cssSelector("input[name^='ra']")).click(); 
// starts with
//driver.findElement(By.cssSelector("input[name*='But']")).click(); 
// contains
  


//---- Let's start with xpath ----//
// syntax:-    //tagname[@attribute='value']

driver.findElement(By.xpath("//a[@class='btn-style class1 class2']")).click();



}
}
