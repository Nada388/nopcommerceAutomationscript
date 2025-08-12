package com.example.tests;

import com.example.Base.BaseTest;
import com.example.pages.HomePage;
import com.example.pages.RegisterPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.*;



public class RegisterTest extends BaseTest {

    @Test
    @Description("Test for submitting registration form")
    public void RegisterForm() throws InterruptedException {

        HomePage homeobt=new HomePage(driver);
        homeobt.GotoRegisterPage();
        RegisterPage RegisterObject=new RegisterPage(driver);
        RegisterObject.FillRegisterform("Nada","Hesham",
                "nada.h@gmail.com","Itqansystems","Password@123","Password@123");
        Thread.sleep(60000);
        String ActualMSG=RegisterObject.VerifyRegisteredUser();
        String expectedMSG= "Your registration completed";
       Assert.assertEquals(ActualMSG,expectedMSG);
}

}
