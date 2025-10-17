package com.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;


class DropDownSelenium {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("This is a placeholder for DropDowns functionality.");
        System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        // WebElement ele=driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        // Select dropdown=new Select(ele);
        // dropdown.selectByIndex(2);
        // System.out.println(dropdown.getFirstSelectedOption().getText());
        // dropdown.selectByVisibleText("USD");
        // System.out.println(dropdown.getFirstSelectedOption().getText());
        // dropdown.selectByVisibleText("INR");
        // System.out.println(dropdown.getFirstSelectedOption().getText());
        // select by value
        // dropdown.selectByValue("AED");
        // System.out.println(dropdown.getFirstSelectedOption().getText());

        // driver.findElement(By.id("divpaxinfo")).click();
        // Thread.sleep(2000);
        // for(int i=1;i<5;i++){
        //     driver.findElement(By.id("hrefIncAdt")).click();
        // }
        // for(int j=1;j<4;j++){
        // driver.findElement(By.id("hrefIncChd")).click();
        // }
        // driver.findElement(By.id("btnclosepaxoption")).click();
        // System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

        // dynamic dropdowns

        driver.findElement(By.cssSelector("#dropdownGroup1 a[value='GAU']")).click();
        driver.findElement(By.cssSelector("#dropdownGroup2 a[value='BLR']")).click();



    }
}
