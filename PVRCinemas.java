package Marathon1;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
public class PVRCinemas {

	public static void main(String[] args) throws InterruptedException {
   ChromeOptions options = new ChromeOptions();
		
		// Launch the browser
		ChromeDriver driver1 = new ChromeDriver(options);
		
		// Load the url - get
		driver1.get("https://www.pvrcinemas.com/");
		
		// Maximize the browser
		driver1.manage().window().maximize();
		
		driver1.findElement(By.xpath("//span[text()='Cinema']")).click();
		Thread.sleep(3000);
		
		driver1.findElement(By.xpath("//span[text()='Select Cinema']")).click();
		Thread.sleep(3000);

		driver1.findElement(By.xpath("(//li[@class='p-dropdown-item'])[3]")).click();

		Thread.sleep(3000);
		driver1.findElement(By.xpath("//span[text()='Tomorrow']")).click();
		Thread.sleep(3000);
		driver1.findElement(By.xpath("(//li[@class='p-dropdown-item'])[4]")).click();
		Thread.sleep(3000);
		driver1.findElement(By.xpath("//span[text()='12:20 PM']/ancestor::li")).click();
		driver1.findElement(By.xpath("//button[@type='submit']")).click();
		
		Thread.sleep(5000);
		driver1.findElement(By.xpath("//button[text()='Accept']")).click();
		Thread.sleep(2000);
		driver1.findElement(By.xpath("//span[@id='CL.CLUB|I:8']")).click();
		
		Thread.sleep(2000);
		driver1.findElement(By.xpath("//button[text()='Proceed']")).click();
		Thread.sleep(2000);
		
		String seatInfo=driver1.findElement(By.xpath("//div[@class='seat-number']/p")).getText();
	System.out.println(seatInfo);
    String seat=driver1.findElement(By.xpath("(//div[@class='grand-tota col-md-3']/h6)[2]/span")).getText();
    System.out.println(seat);
    driver1.findElement(By.xpath("//button[text()='Continue']")).click();
	driver1.getTitle();
	System.out.println(driver1.getTitle());
	driver1.close();
	
	
		
		

		
	}

}
