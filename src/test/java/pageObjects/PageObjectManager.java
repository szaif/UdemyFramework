package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {

    public PageObjectManager(WebDriver driver)
    {
        this.driver = driver;
    }
    public LandingPage landingpage;
    public  WebDriver driver;
    public OffersPage offersPage;

    public LandingPage getLandingPage()
    {
       landingpage = new LandingPage(driver);
       return landingpage;

    }

    public OffersPage getOffersPage()
    {
        offersPage = new OffersPage(driver);
        return offersPage;
    }






}
