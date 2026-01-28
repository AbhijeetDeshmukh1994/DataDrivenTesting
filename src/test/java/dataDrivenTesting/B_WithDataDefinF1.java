package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class B_WithDataDefinF1 {

    public static void main(String[] args) throws EncryptedDocumentException, IOException {
        
        WebDriverManager.chromedriver().setup();
        
        WebDriver driver = new ChromeDriver();
        
        driver.manage().window().maximize();
       
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // Load Excel file
        FileInputStream file = new FileInputStream("D:\\WorkSpace\\DataDrivenTesting\\testdata1\\LoginDetails.xlsx");
        Sheet sh = WorkbookFactory.create(file).getSheet("Sheet1");
        
        // Enter Email
        String email = sh.getRow(0).getCell(0).getStringCellValue();
        driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
        
        // Enter Password (Corrected cell index)
        String password = sh.getRow(0).getCell(1).getStringCellValue();
        driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
        
        // Click on Login
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        
        // Get Actual Text
        String actualText = driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).getText();
        System.out.println("Actual Text: " + actualText);
        
        String expectedText = "My Account";
        boolean result = actualText.equals(expectedText);
        
        if (result) { // Fixed condition
            System.out.println("Test Case Pass");
        } else {
            System.out.println("Test Case Fail");
        }
        
        // Close browser
        driver.quit();
    }
}
