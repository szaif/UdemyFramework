package Stepdefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TextContextSetup;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import static java.lang.Thread.sleep;

public class OfferPageStepDef {

    public WebDriver driver;
    public String landingpageProd;
    public String offerPageProd;
    TextContextSetup textContextSetup;
    PageObjectManager pageObjectManager;

  public OfferPageStepDef( TextContextSetup textContextSetup)
  {
      this.textContextSetup = textContextSetup;
  }

    @Then("User searched  for {string} shortname in Offers page and extracted expected name of product")
    public void userSearchedForShortnameInOffersPageAndExtractedExpectedNameOfProduct(String shortname) throws InterruptedException {
        switchToOfferPage();
        OffersPage offersPage = new OffersPage(textContextSetup.driver);
        offersPage.searchItem(shortname);
        textContextSetup.driver.findElement(By.xpath("//input[@type='search' ]")).sendKeys(shortname);
        WebDriverWait wait = new WebDriverWait(textContextSetup.driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//tr/td[text()='Tomato']")));
        offerPageProd =  offersPage.getProductName();
        System.out.println("Product name  extracted from Offers Page is :" + offerPageProd);
  }

  public void switchToOfferPage()
  {
      //if we are already on Offers Page, we can skip this code
      LandingPage landingpage =textContextSetup.pageObjectManager.getLandingPage();
      //LandingPage landingpage = new LandingPage(textContextSetup.driver);
      landingpage.selecttopDeals();
      Set<String> s1 = textContextSetup.driver.getWindowHandles();
      Iterator<String> i1 = s1.iterator();
      String parentwindow = i1.next();
      String childwindow = i1.next();
      textContextSetup.driver.switchTo().window(childwindow);
  }
    @Then("validate product name in Landing Page matches with the product name in Offers page")
    public void validate_product_name_in_Landing_Page_matches_with_the_product_name_in_offers_page() {
        Assert.assertEquals(textContextSetup.landingpageProd, offerPageProd, "Product name match between landing page and offers page");


    }




}
