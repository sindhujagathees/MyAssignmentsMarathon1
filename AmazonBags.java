package Marathon1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AmazonBags {

	public static void main(String[] args) throws InterruptedException {
    ChromeOptions options = new ChromeOptions();
		
		// Launch the browser
		ChromeDriver driver1 = new ChromeDriver(options);
		
		// Load the url - get
		driver1.get("https://www.amazon.in/");
		
		// Maximize the browser
		driver1.manage().window().maximize();
		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver1.findElement(By.id("twotabsearchtextbox")).sendKeys("bags for boys");
		driver1.findElement(By.id("nav-search-submit-button")).click();
		String resultsFor = driver1.findElement(By.xpath("//span[contains(text(),'results for')]")).getText();
		String searchText = driver1.findElement(By.xpath("(//span[contains(text(),'results for')])/following-sibling::span[2]")).getText();
		System.out.println("Total result count: " + resultsFor + " " + searchText);
		driver1.findElement(By.xpath("//span/a/span[contains(text(),'Skybags')]")).click();
		driver1.findElement(By.xpath("//span/a/span[contains(text(),'Safari')]")).click();
		driver1.findElement(By.xpath("//span[@class='a-button-text a-declarative']")).click();
		Thread.sleep(3000);
		//driver1.findElement(By.xpath("//span[@class='a-dropdown-prompt']")).click();
		driver1.findElement(By.id("s-result-sort-select_4")).click();
		//driver1.findElement(By.xpath("//span[@class='a-price-whole']"));
		//driver1.findElement(By.xpath("//span[@class='a-price-symbol']"));
		String name=driver1.findElement(By.xpath("//h2[@class='a-size-base-plus a-spacing-none a-color-base a-text-normal']/span")).getText();
		String price=driver1.findElement(By.xpath("//span[@class='a-price-whole']")).getText();
		System.out.println("First resulting bag info:"+ name + "" + price);
		String title = driver1.getTitle();
		System.out.println("Page Title " + title);
		//driver1.close();
		
	}
	

}
