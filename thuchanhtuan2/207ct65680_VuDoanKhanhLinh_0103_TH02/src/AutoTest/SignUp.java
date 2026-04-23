package AutoTest;
//Linh
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SignUp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","c:\\ch\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://kiemthutudong.com/blog/");
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("user_login")).sendKeys("PLT Solutions");
		Thread.sleep(2000);
		driver.findElement(By.id("user_pass")).sendKeys("admin@12345");
		Thread.sleep(2000);
		driver.findElement(By.id("wp-submit")).click();
	}

}
