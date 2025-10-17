package pageObjectModel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Logintest {

    WebDriver driver;
    LoginPage loginP;

    @BeforeMethod
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        loginP = new LoginPage(driver);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @DataProvider(name = "data")
    Object[][] fetchData() throws IOException {
        FileInputStream file = new FileInputStream("C:/Users/HP/Downloads/testdata.xlsx/");
        XSSFWorkbook book = new XSSFWorkbook(file);
        XSSFSheet sheet = book.getSheetAt(0);

        int rows = sheet.getLastRowNum();
        int cells = sheet.getRow(0).getLastCellNum();

        Object[][] arr = new Object[rows][cells];

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < cells; j++) {
                arr[i - 1][j] = sheet.getRow(i).getCell(j).toString();
            }
        }

        book.close();
        file.close();

        return arr;
    }

    @Test(dataProvider = "data")
    void loginTest(String user, String pass) {
        loginP.login(user, pass);
        String pageTitle = driver.getTitle();

        // If login is successful, product page will open
        if (pageTitle.contains("Swag Labs")) {
            String prdName = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
            Assert.assertEquals(prdName, "Sauce Labs Backpack");
        } else {
            System.out.println("Login failed for user: " + user);
        }
    }
    
    @AfterMethod
    void teardown(){
    	driver.quit();
    }
   

   
}