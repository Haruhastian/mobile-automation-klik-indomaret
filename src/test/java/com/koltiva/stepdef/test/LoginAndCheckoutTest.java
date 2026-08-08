package com.koltiva.stepdef.test;

import com.koltiva.hooks.Hooks;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import jdk.internal.net.http.common.Log;
import org.junit.Assert;
import purchase.LoginCheckOut;
import purchase.Products;
import utils.PropertyManager;

import java.io.IOException;
import java.util.Properties;

public class LoginAndCheckoutTest {
    private Properties props = new PropertyManager().getPropsDemo();

    private AndroidDriver<AndroidElement> driver;

    public LoginAndCheckoutTest() throws IOException {
        super();
        this.driver = Hooks.driver;
    }

    @Given("The user opens the Klik Indomaret app")
    public void testClick(){
        System.out.println("The user opens the Klik Indomaret app");
    }


    @And("The user gives valid credentials")
    public void givesCredentials() {
        LoginCheckOut waitGroceryDisplayed = new LoginCheckOut(driver);
        waitGroceryDisplayed.isGroceryDisplayed();
        LoginCheckOut clickOnAkun = new LoginCheckOut(driver);
        clickOnAkun.setClickOnAkun();
        LoginCheckOut clickOnMasukDaftar = new LoginCheckOut(driver);
        clickOnMasukDaftar.setClickOnMasukDaftar();
        LoginCheckOut clickOnTextMasukkanEmail = new LoginCheckOut(driver);
        clickOnTextMasukkanEmail.setClickOnTextMasukkanEmail();
        // Masukkan Email
        System.out.println("EMAIL: [" + props.getProperty("email") + "]");
        System.out.println("Current Context: " + driver.getContext());
        System.out.println("Available Contexts: " + driver.getContextHandles());
        LoginCheckOut fillOnEmail = new LoginCheckOut(driver);
        fillOnEmail.setFillOnEmail(props.getProperty("email", "mrsamaelmorningstar@gmail.com"));

    }




}
