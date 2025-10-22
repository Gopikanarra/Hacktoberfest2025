package com.demo;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
// when u click runall then it will run all the testng files in the project in alphabetical order
class TestNg{
    public static void main(String args[]){
        System.out.println("TestNg setup successful");
        TestNg test=new TestNg();
        test.demoTest();

    }
    @Test
    public void demoTest(){
        System.out.println("This is a demo test method");
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        driver.findElement(By.name("q")).sendKeys("hii",Keys.ENTER);
        System.out.println(driver.getTitle());
        driver.quit();
    }
}
