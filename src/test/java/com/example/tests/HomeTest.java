package com.example.tests;

import com.example.Base.BaseTest;
import com.example.pages.HomePage;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    @Test

    public void GotoRegisterPage(){
        HomePage homeObject=new HomePage(driver);
        homeObject.GotoRegisterPage();
    }
}
