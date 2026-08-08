package purchase;

import com.fasterxml.jackson.databind.ser.Serializers;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.cucumber.java.bs.A;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en_scouse.An;
import pages.base.BasePage;

import java.util.HashMap;

public class LoginCheckOut extends BasePage {
    @AndroidFindBy (xpath = "//*[@text=\"Grocery\"]")
    private MobileElement groceryText;
    @AndroidFindBy (xpath = "(//android.widget.TextView[@resource-id=\"com.indomaret.klikindomaret:id/72q\"])[3]")
    private MobileElement clickOnAkun;
    @AndroidFindBy (id = "com.indomaret.klikindomaret:id/ghk")
    private MobileElement clickOnMasukDaftar;
    @AndroidFindBy (xpath = "//android.widget.EditText[@text=\"Masukkan Nomor Handphone atau Email\"]")
    private MobileElement clickOnTextMasukkanEmail;
    @AndroidFindBy (xpath = "//android.widget.EditText[@text=\"Masukkan Nomor Handphone atau Email\"]")
    private MobileElement emailField;


    public LoginCheckOut(AndroidDriver<AndroidElement> driver) {
        super(driver);
    }

    public String isGroceryDisplayed(){
        waitForVisibility(groceryText);
        return getText(groceryText, "groceryText");
    }
    public void setClickOnAkun(){
        click(clickOnAkun);
    }
    public void setClickOnMasukDaftar(){
        click(clickOnMasukDaftar);
    }
    public void setClickOnTextMasukkanEmail(){
        click(clickOnTextMasukkanEmail);
        clear(clickOnTextMasukkanEmail);
    }
    public void setFillOnEmail(String email){
        sendKeys(emailField, email);
    }

}


