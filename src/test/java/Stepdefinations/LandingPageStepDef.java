package Stepdefinations;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pageObjects.LandingPage;
import utils.TextContextSetup;

import java.util.Iterator;
import java.util.Set;

import static java.lang.Thread.sleep;


public class LandingPageStepDef {

    public WebDriver driver;
    public String landingpageProd;
    public String offerPageProd;
    TextContextSetup textContextSetup;


    public LandingPageStepDef(TextContextSetup textContextSetup)
    {
        this.textContextSetup = textContextSetup;
    }

    @Given("User is on GreenKart landing page")
    public void user_is_on_green_kart_landing_page() {
        textContextSetup.driver = new ChromeDriver();
        textContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
    }

    @When("User searched  with shortname {string} and extracted  actual name of product")
    public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
        //to call methods of Landing Page we create obj of that class
        LandingPage landingpage = textContextSetup.pageObjectManager.getLandingPage();
        landingpage.searchItem(shortName);
        textContextSetup.landingpageProd = landingpage.getProductName().split("-")[0].trim();
        System.out.println("Product name extracted from Landing page is :"  + landingpageProd);
        Thread.sleep(1000);
    }

}




