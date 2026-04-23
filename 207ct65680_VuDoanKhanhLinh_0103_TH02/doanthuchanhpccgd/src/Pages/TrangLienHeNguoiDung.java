package Pages;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileReader;
import java.io.IOException;

public class TrangLienHeNguoiDung {
    private WebDriver driver;
    private WebDriverWait wait;

    public TrangLienHeNguoiDung(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
    }

    // Locators
    private By btnDangNhap = By.id("OpenIdConnect");
    private By byEmail = By.xpath("//input[@type='email']");
    private By byPass = By.xpath("//input[@type='password']");
    private By btnNext = By.id("idSIButton9");
    private By btnYes = By.id("idSIButton9");
    
    private By nguoiDungMenu = By.xpath("/html/body/div[2]/div[1]/div[2]/ul/li[3]/a");
    private By btnThemNguoiDung = By.xpath("/html/body/div[2]/div[2]/div[3]/div/section/div[2]/div[2]/div/div/div[1]/div[2]/div/div[2]/button/span");
    private By inputMaGV = By.id("staff_id");
    private By inputTenGV = By.id("full_name");
    private By inputEmail = By.id("email");
    private By dropdownLoaiGV = By.id("select2-type-container");
    private By optionLoaiGV = By.xpath("/html/body/div[3]/div[2]/form/div[4]/div/span[2]/span/span[2]/ul/li[1]");
    private By dropdownRole = By.xpath("/html/body/div[3]/div[2]/form/div[5]/div/span[1]/span[1]/span/span[1]");
    private By optionRole = By.xpath("/html/body/div[3]/div[2]/form/div[5]/div/span[2]/span/span[2]/ul/li[3]");
    private By btnLuu = By.xpath("/html/body/div[3]/div[2]/form/div[7]/button[2]");
    private By inputTimKiem = By.xpath("/html/body/div[2]/div[2]/div[3]/div/section/div[2]/div[2]/div/div/div[1]/div[2]/div/div[1]/div/label/input");
    private By btnChinhSua = By.xpath("/html/body/div[2]/div[2]/div[3]/div/section/div[2]/div[2]/div/div/table/tbody/tr[1]/td[7]/a[1]/i");
    private By btnXoa = By.xpath("/html/body/div[2]/div[2]/div[3]/div/section/div[2]/div[2]/div/div/table/tbody/tr/td[7]/a[2]/i");
    private By btnXacNhanXoa = By.xpath("/html/body/div[3]/div/div[6]/button[1]");
    private By thongBao = By.id("swal2-html-container");
    private By btnHuy = By.xpath("/html/body/div[3]/div[2]/form/div[7]/button[1]");
    private By btnClose = By.id("btnClose");
    private By btnOK = By.xpath("/html/body/div[4]/div/div[6]/button[1]");

    public void login(String email, String password) {
        driver.findElement(btnDangNhap).click();
        driver.switchTo().window((String) driver.getWindowHandles().toArray()[1]);
        driver.findElement(byEmail).sendKeys(email);
        driver.findElement(btnNext).click();
        driver.findElement(byPass).sendKeys(password);
        driver.findElement(btnNext).click();
        driver.findElement(btnYes).click();
    }

    public void themNguoiDungTuFile(String filePath) throws IOException, ParseException {
        JSONParser parser = new JSONParser();
        JSONArray giangVienList = (JSONArray) parser.parse(new FileReader(filePath));

        for (Object obj : giangVienList) {
            JSONObject gv = (JSONObject) obj;
            themNguoiDung(
                (String) gv.get("staff_id"),
                (String) gv.get("full_name"),
                (String) gv.get("email")
            );
        }
    }

    public void themNguoiDung(String staffId, String fullName, String email) {
        wait.until(ExpectedConditions.elementToBeClickable(nguoiDungMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(btnThemNguoiDung)).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(inputMaGV)).sendKeys(staffId);
        wait.until(ExpectedConditions.elementToBeClickable(inputTenGV)).sendKeys(fullName);
        wait.until(ExpectedConditions.elementToBeClickable(inputEmail)).sendKeys(email);
        
        wait.until(ExpectedConditions.elementToBeClickable(dropdownLoaiGV)).click();
        wait.until(ExpectedConditions.elementToBeClickable(optionLoaiGV)).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(dropdownRole)).click();
        wait.until(ExpectedConditions.elementToBeClickable(optionRole)).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(btnLuu)).click();
    }

    public void timKiemNguoiDung(String keyword) {
        wait.until(ExpectedConditions.elementToBeClickable(nguoiDungMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(inputTimKiem)).sendKeys(keyword);
    }

    public void chinhSuaNguoiDung(String maGV, String tenGV) {
        wait.until(ExpectedConditions.elementToBeClickable(btnChinhSua)).click();
        
        WebElement maGVElement = wait.until(ExpectedConditions.elementToBeClickable(inputMaGV));
        maGVElement.clear();
        maGVElement.sendKeys(maGV);
        
        WebElement tenGVElement = wait.until(ExpectedConditions.elementToBeClickable(inputTenGV));
        tenGVElement.clear();
        tenGVElement.sendKeys(tenGV);
        
        wait.until(ExpectedConditions.elementToBeClickable(btnLuu)).click();
    }

    public void xoaNguoiDung() {
        wait.until(ExpectedConditions.elementToBeClickable(btnXoa)).click();
        wait.until(ExpectedConditions.elementToBeClickable(btnXacNhanXoa)).click();
    }

    public String getThongBao() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(thongBao)).getText();
    }

    public void clickOK() {
        wait.until(ExpectedConditions.elementToBeClickable(btnOK)).click();
    }

    public void clickHuy() {
        wait.until(ExpectedConditions.elementToBeClickable(btnHuy)).click();
    }

    public void closePopup() {
        wait.until(ExpectedConditions.elementToBeClickable(btnClose)).click();
    }
}