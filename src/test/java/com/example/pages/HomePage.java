package com.example.pages;

import com.example.Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v85.backgroundservice.BackgroundService;

import java.sql.Driver;

public class HomePage extends BasePage {
//public WebDriver driver;

    public  HomePage(WebDriver driver){
        super(driver);
    }

    public void GotoRegisterPage(){

        WebElement registerLink = driver.findElement(By.className("ico-register"));
        registerLink.click();
    }
    public void FillData(By locator, String text) {
       driver.findElement(locator).sendKeys(text);
    }
    public void click(By locator) {
        driver.findElement(locator).click();
    }

}


