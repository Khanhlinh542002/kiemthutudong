package test;
//Linh
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestTuDong {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","c:\\ch\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("https://xaydungphanmem.com");
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/header/div/div/div[2]/div[2]/div[1]/div[2]/nav/ul/li[1]/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/header/div/div/div[2]/div[2]/div[1]/div[3]/form/input")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.name("search")).sendKeys("Kiểm thử phần mềm");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/header/div/div/div[2]/div[2]/div[1]/div[3]/form/div/i")).click();
		
	}

}
