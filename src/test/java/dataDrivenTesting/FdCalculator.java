package dataDrivenTesting;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FdCalculator {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		   WebDriverManager.chromedriver().setup();
	        
	        WebDriver driver = new ChromeDriver();
	        
	        driver.manage().window().maximize();
	       
	        driver.get("https://www.sbisecurities.in/calculators/fd-calculator");
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	     String filePath = "D:\\WorkSpace\\DataDrivenTesting\\testdata1\\DataPassTable.xlsx";
	       
	      
	        int rows = ExcelUtils.getRowCount(filePath, "Sheet1");
	        
	        for (int i=1;i<=rows;i++)
	        {
	        	// 1] read data from excel
	        	
	        	String fdInvestment = ExcelUtils.getCellData(filePath, "Sheet1", i, 0);
	        	String NoOfYears = ExcelUtils.getCellData(filePath, "Sheet1", i, 1);
	        	String IntrestRate = ExcelUtils.getCellData(filePath, "Sheet1", i, 2);
	        	String compondingFrequency = ExcelUtils.getCellData(filePath, "Sheet1", i, 3);
	        	String maturityValue = ExcelUtils.getCellData(filePath, "Sheet1", i, 4);
	        	
	        	// 2] Pass data from application.
	        	
	        	driver.findElement(By.xpath("//div[@class='input-group']//input[@id='input_fd_investment']")).sendKeys(fdInvestment);
	        	driver.findElement(By.xpath("(//input[@id='input_fd_investment'])[2]")).sendKeys(NoOfYears);
	        	driver.findElement(By.xpath("//input[@id='input_interest']")).sendKeys(IntrestRate);
	        	
	            driver.findElement(By.id("frequency")).click();
	        	//perdrp.selectByVisibleText(compondingFrequency);
	        	
	        	Select perdrp = new Select (driver.findElement(By.xpath("//select[@id='frequency']")));
	        	perdrp.selectByVisibleText(compondingFrequency);
	        	
	        	          // steps
	        	/*
	        	Select perdrp = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
	        	List<WebElement> options = perdrp.getOptions();
	        	for (WebElement option : options) {
	        	    System.out.println(option.getText()); // Check available options
	        	}
	        	*/
                /*
	        	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        	WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@id='frequency']")));
	        	Select perdrp1 = new Select(dropdown);
	        	perdrp1.selectByVisibleText(compondingFrequency);
                 */
	        	
	        	
	        	
	        	
	        	
	        	driver.findElement(By.xpath("//button[normalize-space()='Calculate']")).click();
	        	
	        	
	        	// 3] Validation
	        	
//	        	
	        	
	        	

	        	// 1] Get the raw value from the web
	        	String rawValue = driver.findElement(By.cssSelector("#lumpsum_return > p:nth-child(1) > span")).getText();
	        	System.out.println("Raw Value from Web: " + rawValue);

	        	// 2] Clean the value properly
	        	String cleanedValue = rawValue.replaceAll("[^0-9.]", "").trim();  // Removes ₹, spaces, and commas
	        	System.out.println("Cleaned Value: " + cleanedValue);  // Debugging

	        	// 3] Ensure no hidden characters remain
	        	cleanedValue = cleanedValue.replace("\u00A0", "");  // Removes non-breaking space if any

	        	// 4] Convert to double for comparison
	        	try {
	        	    double actualMaturityValue = Double.parseDouble(cleanedValue);
	        	    double expectedMaturityValue = Double.parseDouble(maturityValue);

	        	    if (actualMaturityValue == expectedMaturityValue) {
	        	        System.out.println("Test Pass...");
	        	        ExcelUtils.setCellData(filePath, "Sheet1", i, 6, "Passed");
	        	        ExcelUtils.fillGreenColor(filePath, "Sheet1", i, 6);
	        	    } else {
	        	        System.out.println("Test Fail...");
	        	        ExcelUtils.setCellData(filePath, "Sheet1", i, 6, "Failed");
	        	        ExcelUtils.fillRedColor(filePath, "Sheet1", i, 6);
	        	    }
	        	} catch (NumberFormatException e) {
	        	    System.out.println("Error in number conversion: " + cleanedValue);
	        	    e.printStackTrace();
	        	}


	        	
	        	Thread.sleep(3000);
	        	
	         }
		
	        driver.quit();
	        
	}

}
