package com.example.pages;

import com.example.Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class RegisterPage extends HomePage {


    private By Gender=By.id("gender-female");
   private By FnameField=By.id("FirstName");
    private By Lnamefield=By.id("LastName");
    private By Emailfield=By.id("Email");
    private By companyNamefield=By.id("Company");
    private By Passwordfield=By.id("Password");
    private By ConfirmPasswordfield=By.id("ConfirmPassword");
    private By registerBtn = By.id("register-button");
    private By confirmationMessage = By.className("result");


    public RegisterPage(Object driver) {
        super((WebDriver) driver);
    }

    public void FillRegisterform(String firstname, String LastName, String Emaill, String ComName, String Pass, String confirmPass){
        driver.findElement(Gender).click();
        driver.findElement(FnameField).sendKeys(firstname);
        driver.findElement(Lnamefield).sendKeys(LastName);
        driver.findElement(Emailfield).sendKeys(Emaill);
        driver.findElement(companyNamefield).sendKeys(ComName);
        driver.findElement(Passwordfield).sendKeys(Pass);
        driver.findElement(ConfirmPasswordfield).sendKeys(confirmPass);
        driver.findElement(registerBtn).click();
    }
    public String VerifyRegisteredUser() {
        return driver.findElement(confirmationMessage).getText();
    }

}
