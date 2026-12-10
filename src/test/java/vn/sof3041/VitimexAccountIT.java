package vn.sof3041;

import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertFalse;

@EnabledIfEnvironmentVariable(named = "VITIMEX_RUN_LIVE", matches = "true")
class VitimexAccountIT {
    private static final String SITE = "https://vitimex.com.vn";
    private static final By HO = By.id("last_name");
    private static final By TEN = By.id("first_name");
    private static final By EMAIL_DANG_KY = By.id("email");
    private static final By EMAIL_DANG_NHAP = By.id("customer_email");
    private static final By MAT_KHAU = By.cssSelector("input[type='password']");
    private static final By NUT_GUI = By.cssSelector("input[type='submit'], button[type='submit']");
    private static final By DA_DANG_NHAP = By.cssSelector("a[href*='/account/logout']");

    @Test
    void dangKySauDoDangNhapBangCungTaiKhoan() {
        String email = bienBatBuoc("VITIMEX_EMAIL");
        String matKhau = bienBatBuoc("VITIMEX_PASSWORD");

        WebDriver dangKy = new ChromeDriver();
        try {
            dangKy.get(SITE + "/account/register");
            WebElement ho = cho(dangKy).until(ExpectedConditions.visibilityOfElementLocated(HO));
            WebElement form = ho.findElement(By.xpath("ancestor::form[1]"));
            ho.sendKeys("Nguyen");
            dien(form.findElement(TEN), "Kiem Thu");
            dien(form.findElement(EMAIL_DANG_KY), email);
            dien(form.findElement(MAT_KHAU), matKhau);
            guiVaChoChuyenTrang(dangKy, form, HO, "đăng ký");
            xacNhanDaDangNhap(dangKy, "đăng ký");
        } finally {
            dangKy.quit();
        }

        WebDriver dangNhap = new ChromeDriver();
        try {
            dangNhap.get(SITE + "/account/login");
            WebElement emailInput = cho(dangNhap).until(
                    ExpectedConditions.visibilityOfElementLocated(EMAIL_DANG_NHAP));
            WebElement form = emailInput.findElement(By.xpath("ancestor::form[1]"));
            dien(emailInput, email);
            dien(form.findElement(MAT_KHAU), matKhau);
            guiVaChoChuyenTrang(dangNhap, form, EMAIL_DANG_NHAP, "đăng nhập lại");
            xacNhanDaDangNhap(dangNhap, "đăng nhập lại");
        } finally {
            dangNhap.quit();
        }
    }

    private static void dien(WebElement o, String noiDung) {
        o.clear();
        o.sendKeys(noiDung);
    }

    private static void guiVaChoChuyenTrang(WebDriver driver, WebElement form, By input, String buoc) {
        WebElement nutGui = form.findElements(NUT_GUI).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Thiếu nút gửi ở bước " + buoc));
        cho(driver).until(ExpectedConditions.elementToBeClickable(nutGui)).click();
        cho(driver).withMessage("Biểu mẫu vẫn hiện sau bước " + buoc
                + ". Kiểm tra lỗi xác thực, email đã dùng hoặc reCAPTCHA.")
                .until(ExpectedConditions.invisibilityOfElementLocated(input));
    }

    private static void xacNhanDaDangNhap(WebDriver driver, String buoc) {
        driver.get(SITE + "/account");
        cho(driver).withMessage("Thiếu liên kết đăng xuất sau bước " + buoc)
                .until(ExpectedConditions.presenceOfElementLocated(DA_DANG_NHAP));
        assertFalse(driver.getCurrentUrl().contains("/account/login"),
                "Trang tài khoản chuyển về đăng nhập sau bước " + buoc);
    }

    private static WebDriverWait cho(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    private static String bienBatBuoc(String ten) {
        String giaTri = System.getenv(ten);
        if (giaTri == null || giaTri.isBlank()) {
            throw new IllegalStateException("Thiếu biến môi trường " + ten);
        }
        return giaTri;
    }
}
