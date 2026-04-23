package NG;

import Pages.TrangLienHeNguoiDung;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.IOException;
import java.text.ParseException;

public class NguoiDungTest {
    private WebDriver driver;
    private TrangLienHeNguoiDung trangLienHe;
    private String baseUrl = "https://cntttest.vanlanguni.edu.vn:18081/Phancong02/Account/Login";

    @BeforeTest
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-web-security");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(baseUrl);
        trangLienHe = new TrangLienHeNguoiDung(driver);
        trangLienHe.login("linh.207ct65680@vanlanguni.vn", "VLU05042002");
    }

    @Test(priority = 1)
    public void newmember() throws IOException, ParseException, org.json.simple.parser.ParseException {
        trangLienHe.themNguoiDungTuFile("C:\\ch\\filesth\\gv.json");
        System.out.println("Thêm người mới thành công");
    }

    @Test(priority = 2)
    public void TrongButton() {
        trangLienHe.themNguoiDung("", "", "");
        // Kiểm tra các thông báo lỗi
        System.out.println("Kiểm tra thông báo khi không nhập thông tin");
    }

    @Test(priority = 3)
    public void nguoidungdatontai() throws IOException, ParseException {
        trangLienHe.themNguoiDung("12312", "123123", "xuan.2174802010136@vanlanguni.vn");
        String thongBao = trangLienHe.getThongBao();
        System.out.println(thongBao.equals("Người dùng đã có trong hệ thống") ? 
            "Thông báo như mong đợi: " + thongBao : 
            "Thông báo không như mong đợi: " + thongBao);
        trangLienHe.clickOK();
        trangLienHe.closePopup();
    }

    @Test(priority = 4)
    public void Timkiemnguoidungbangmagv() {
        trangLienHe.timKiemNguoiDung("00312456789");
        System.out.println("Tìm kiếm bằng mã GV");
    }

    @Test(priority = 5)
    public void Timkiemnguoidungbangtengv() {
        trangLienHe.timKiemNguoiDung("cuongdemo");
        System.out.println("Tìm kiếm bằng tên GV");
    }

    @Test(priority = 6)
    public void Timkiemnguoidungbangemail() {
        trangLienHe.timKiemNguoiDung("phamthioo@vanlanguni.vn");
        System.out.println("Tìm kiếm bằng email");
    }

    @Test(priority = 7)
    public void suathanhcong() {
        trangLienHe.chinhSuaNguoiDung("0412356789", "^^^^");
        System.out.println("Chỉnh sửa người dùng thành công");
    }

    @Test(priority = 8)
    public void suathatbainguoidungdatontai() {
        trangLienHe.chinhSuaNguoiDung("2343453", "^^^^");
        String thongBao = trangLienHe.getThongBao();
        System.out.println(thongBao.equals("Người dùng đã có trong hệ thống") ? 
            "Thông báo như mong đợi: " + thongBao : 
            "Thông báo không như mong đợi: " + thongBao);
        trangLienHe.clickOK();
    }

    @Test(priority = 9)
    public void suathatbaimagvsaicuphap() {
        trangLienHe.chinhSuaNguoiDung("@@@", "^^^^");
        System.out.println("Kiểm tra thông báo sai cú pháp mã GV");
        trangLienHe.clickHuy();
    }

    @Test(priority = 10)
    public void Xoanguoidungthanhcong() {
        trangLienHe.xoaNguoiDung();
        System.out.println("Xóa người dùng thành công");
    }

    @Test(priority = 11)
    public void Xoanguoidungthatbai() {
        trangLienHe.xoaNguoiDung();
        String thongBao = trangLienHe.getThongBao();
        System.out.println(thongBao.contains("Không thể xóa do giảng viên này đã được phân công trong hệ thống") ? 
            "Thông báo như mong đợi: " + thongBao : 
            "Thông báo không như mong đợi: " + thongBao);
        trangLienHe.clickOK();
    }

    @AfterTest
    public void afterTest() {
        driver.quit();
    }
}