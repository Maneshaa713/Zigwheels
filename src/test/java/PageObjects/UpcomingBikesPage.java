package PageObjects;

import Utils.Excelwriter;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class UpcomingBikesPage extends BasePage{
    JavascriptExecutor js=(JavascriptExecutor) driver;
    By honda=By.xpath("//*[text()='Honda']");
    By printvals=By.className("p-15");
    Excelwriter excelwriter;

    public UpcomingBikesPage(WebDriver driver) {
        super(driver);
    }

    public void SelectHonda(){
        WebElement brand = driver.findElement(honda);
        js.executeScript("arguments[0].click()", brand);
    }
    public void bikedetailsall(){

        excelwriter=new Excelwriter("Upcoming bikes under 4lakhs");
        excelwriter.headerbike();
        List<WebElement> list = driver.findElements(printvals);
        int rowindex=1;

        for (WebElement d : list) {
            String total = d.getText();
            String s = total.split("\n")[1];

            if (s.contains("Rs")) {
                if (s.contains("Lakh")) {
                    String k = s.split(" ")[1];
                    String sr = k.substring(0, k.length() - 3);
                    int n = Integer.parseInt(sr);

                    if (n < 4) {
                        String name = total.split("\n")[0];
                        String launch = total.split("\n")[2];
                        System.out.println(name + " || " + s + " || " + launch);
                        excelwriter.upcomingbikes(name,s,launch,rowindex);
                        rowindex++;
                    }
                } else {
                    String name = total.split("\n")[0];
                    String launch = total.split("\n")[2];
                    System.out.println(name + " || " + s + " || " + launch);
                    excelwriter.upcomingbikes(name,s,launch,rowindex);
                    rowindex++;
                }
            }
        }
        excelwriter.savetofile("test-output/excel/bike.xlsx");
    }
}
