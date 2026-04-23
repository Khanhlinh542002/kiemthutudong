import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//Linh
public class Bai05 {
    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
        System.setProperty("webdriver.chrome.driver", "c:\\ch\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://xaydungphanmem.com");
        WebElement link = driver.findElement(By.linkText("Liên Hệ"));
        link.click();

        driver.findElement(By.id("name")).sendKeys("Selenium Automation Testing");
        Thread.sleep(1000);

        driver.findElement(By.name("email")).sendKeys("kttudong@gmail.com");
        Thread.sleep(1000);

        driver.findElement(By.name("number")).sendKeys("0988777777");
        Thread.sleep(1000);

        driver.findElement(By.name("message"))
              .sendKeys("Khi kiểm thử hệ thống, môi trường để kiểm thử phải được thiết lập " +
                        "càng giống như môi trường thực tế càng tốt để tối thiểu hóa những rủi ro và " +
                        "giả lập số lượng người dùng giống với thực tế để mang lại một hệ thống phần mềm tốt nhất cho khách hàng.");
        Thread.sleep(1000);

        driver.findElement(By.xpath("/html/body/div[1]/section/div/div[2]/div[2]/form/div[3]/button")).click();
        Thread.sleep(2000);
    }
}