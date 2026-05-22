package stepdefinition;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.UpcomingBikesPage;
import PageObjects.UsedCarsPage;
import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;


public class GettingUsedCars {

    WebDriver driver;
    HomePage hp;
    UpcomingBikesPage up;
    UsedCarsPage uc;
    LoginPage lp;

    @Given("User navigates to zigwheels main page")
    public void User_navigates_to_ZigWheels_homepage(){
        driver=Hooks.getDriver();
        hp=new HomePage(driver);
        up=new UpcomingBikesPage(driver);

    }

    @When("User clicks on new bikes and selects upcoming Honda bikes")
    public void select_upcoming_bikes() {
        hp.GoToUpcomingBikes();
        up.SelectHonda();
    }

    @Then("Print all bike details with price less than 4 lakh")
    public void print_bike_details() {
        up.bikedetailsall();
    }

    @Given("User navigates to used cars page")
    public void User_navigates_to_used_cars_page(){
        driver=Hooks.driver;
        hp=new HomePage(driver);
        uc=new UsedCarsPage(driver);
    }
    @When("User navigates to used cars in Chennai")
    public void navigate_used_cars() {
        hp.GoToUsedCars();
        uc.UsedCars();
    }

    @Then("Print all popular car models")
    public void print_models() {
        uc.PopularCarsChennai();
    }

    @Given("user navigates to login page")
    public void user_navigates_to_login_page(){
        driver=Hooks.driver;
        lp=new LoginPage(driver);
    }
    @When("User tries to login using Google")
    public void google_login() {
        lp.GoToGoogle();
    }

    @Then("Validate invalid email error message")
    public void validate_error() {
        lp.errormessage();
        lp.screenshot();
    }


}