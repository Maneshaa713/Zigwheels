package PageObjects;

import Utils.Excelwriter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class UsedCarsPage extends BasePage {
    By location = By.xpath("//a[@data-value='Chennai']");
    By carnames = By.xpath(
            "//div[@class='pl-30 zw-sr-paddingLeft']/child::a");
    Excelwriter excelwriter;

    public UsedCarsPage(WebDriver driver) {
        super(driver);
    }


    public void UsedCars() {
        wait.until(ExpectedConditions.elementToBeClickable(location)).click();
        try{
            wait.until(ExpectedConditions.stalenessOf(
                    driver.findElement(carnames)
            ));

        }catch(Exception e){
            System.out.println("Selected chennai");
        }

    }

    public void PopularCarsChennai() {
        List<WebElement> models = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(carnames)
        );

        System.out.println("Popular Models ");

        for (WebElement model : models) {
            String s = model.getText().trim().split("\n")[0];
            System.out.println(s);
        }

        excelwriter=new Excelwriter("Popular Used Cars");
        excelwriter.writeusedcars(models);
        excelwriter.savetofile("test-output/excel/Popularcars.xlsx");
    }
}

