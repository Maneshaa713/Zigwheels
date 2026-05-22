package Utils;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebElement;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class Excelwriter {
    XSSFWorkbook wb;
    XSSFSheet sh;

    public Excelwriter(String sheetname){
        wb=new XSSFWorkbook();
        sh=wb.createSheet(sheetname);
    }
    public void savetofile(String filepath){
        try {
            FileOutputStream writer = new FileOutputStream(filepath);
            wb.write(writer);
            wb.close();
            writer.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public void writeusedcars(List<WebElement> usedcars){
        XSSFRow headerrow=sh.createRow(0);
        XSSFCell headercell=headerrow.createCell(0);
        headercell.setCellValue("Popular Cars");

        for (int i=0;i<usedcars.size();i++){
            XSSFRow currentrow=sh.createRow(i+1);
            XSSFCell currentcell=currentrow.createCell(0);
            currentcell.setCellValue(usedcars.get(i).getText());
        }
    }
    public void headerbike(){
        XSSFRow headerrow=sh.createRow(0);
        headerrow.createCell(0).setCellValue("Bike Name");
        headerrow.createCell(1).setCellValue("Price");
        headerrow.createCell(2).setCellValue("Launch Date");
    }

    public void upcomingbikes(String name,String price,String date,int rowindex){
        XSSFRow bikerow=sh.createRow(rowindex);
        XSSFCell namecell= bikerow.createCell(0);
        XSSFCell pricecell= bikerow.createCell(1);
        XSSFCell datecell= bikerow.createCell(2);
        namecell.setCellValue(name);
        pricecell.setCellValue(price);
        datecell.setCellValue(date);
    }

}
