package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class LoginPage extends BasePage{
    By icon=By.xpath("//*[@id='des_lIcon']");
    By googleicon=By.xpath("//*[@id=\"myModal3-modal-content\"]/div[1]/div/div[3]/div[6]/div/span[1]");
    By value=By.xpath("//input[@type='email']");
    By buttonproceed=By.xpath("//span[text()='Next']");
    By errormsg=By.xpath("//div[@class='Ekjuhf Jj6Lae']");

    JavascriptExecutor js=(JavascriptExecutor) driver;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void GoToGoogle(){
        js.executeScript("window.scrollTo(0,0);");

        driver.findElement(icon).click();

        WebElement googleBtn = wait.until(ExpectedConditions.presenceOfElementLocated(googleicon));
        googleBtn.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        List<String> winIds = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(winIds.get(1));
    }

    public void errormessage(){
        driver.findElement(value).sendKeys("zig@.com");

        driver.findElement(buttonproceed).click();

        String error = driver.findElement(errormsg).getText();
        System.out.println(error);
    }
    public void screenshot(){takescreenshot(driver);}
}
