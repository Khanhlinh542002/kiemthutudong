import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class FirstDemo {
//Linh
	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","c:\\ch\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://xaydungphanmem.com");
		Thread.sleep(3000);
		
		String KetQuaMongDoi = "Trang Chủ - PLT Solution - Chia sẻ kiến thức";
		String KetQuaThucTe = driver.getTitle();
		
		if (KetQuaThucTe.contentEquals(KetQuaMongDoi)) {
			System.out.println("PASS");
			System.out.println("Ket qua mong doi la: " + KetQuaMongDoi);
			System.out.println("Ket qua thuc te la: " + KetQuaThucTe);
		}else {
			System.out.println("FAIL");
			System.out.println("Ket qua mong doi la: " + KetQuaMongDoi);
			System.out.println("Ket qua thuc te la: " + KetQuaThucTe);
		}
		driver.close();

	}

}
