package Marathon1;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class loginIRCTC {
public static void main(String[] args)throws InterruptedException {
		
		
		ChromeOptions option1 = new ChromeOptions();
		
		// Launch the browser
		
		//option1.addArguments("--disable-notification");
		ChromeDriver driver1 =new ChromeDriver(option1);
		
		// Load the url - get
				driver1.get("https://www.irctc.co.in/");
				
				// Maximize the browser
				driver1.manage().window().maximize();
				//Adding implocit wait
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//closing the banner
		//driver1.findElement(By.id("disha-banner-close")).click();
		//Thread.sleep(3000);
		
		driver1.findElement(By.xpath("//button[text()='OK']")).click();
		Thread.sleep(3000);
		driver1.findElement(By.xpath("(//label[text()='FLIGHTS'])[2]")).click();
		//Getting the address of all open windows
		Set<String>allAddress=driver1.getWindowHandles();
		// Defining arraylist to store the address
		List<String>address=new ArrayList<String>(allAddress);
		//Transfering to flight page
		driver1.switchTo().window(address.get(1));
		//Getting the title
		String ChildTitle=driver1.getTitle();
		//Printing the title
		System.out.println("Title of flights page:"+ChildTitle);
		//Transfering to the parent window
		driver1.switchTo().window(address.get(0));
		//Closing the parent window
		driver1.close();

}
}
