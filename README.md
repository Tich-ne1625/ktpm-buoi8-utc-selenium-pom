# Bài tập nộp sau buổi 8 — Selenium Page Object Model

Bài thực hành Kiểm thử phần mềm, theo **trang 63/67 của buoi8.pdf**. Website thực hiện: https://vanphongdientu.utc.edu.vn/Login.

## Nội dung đáp ứng

| Yêu cầu | Cài đặt |
| --- | --- |
| LoginPage theo Page Object Model | `pages/BasePage.java`, `pages/LoginPage.java`, `pages/HomePage.java` |
| Ca đăng nhập thành công | `LoginTest.loginWithValidCredentials` |
| Ca validation khi bỏ trống mật khẩu | `LoginTest.emptyPasswordShowsValidationError` |
| Explicit Wait với ExpectedConditions | Chờ phần tử hiện, có thể bấm, thông báo lỗi và chuyển trang |
| Không dùng Thread.sleep() | Toàn bộ chờ giao diện dùng WebDriverWait |
| Chạy headless từ dòng lệnh | Chrome `--headless=new`, bật mặc định |

## Yêu cầu môi trường

- JDK 17 trở lên; `java` có trong PATH và JAVA_HOME trỏ tới JDK.
- Google Chrome và kết nối Internet. Selenium Manager tự tìm/tải ChromeDriver.
- Không cần cài Maven nếu dùng Maven Wrapper kèm repo.

## Chạy trên Windows PowerShell

Chạy ca validation, không cần tài khoản:

```powershell
.\mvnw.cmd "-Dtest=LoginTest#emptyPasswordShowsValidationError" test
```

Chạy cả bộ:

```powershell
.\mvnw.cmd test
```

Linux/macOS: `sh ./mvnw test`.

Ca thành công cần tài khoản **Văn phòng điện tử UTC** hợp lệ. Đăng nhập Google SSO là luồng khác, không nằm trong hai ca này. Tạo `.env` từ `.env.example`, tự điền thông tin trên máy:

```dotenv
UTC_USER=ten_dang_nhap_cua_ban
UTC_PASS=mat_khau_cua_ban
```

Nếu mật khẩu có ký tự đặc biệt như `#`, dùng dấu nháy theo cú pháp dotenv. Có thể đặt biến môi trường UTC_USER, UTC_PASS thay cho `.env`; biến môi trường được ưu tiên. `.env` bị loại khỏi Git. Không ghi mật khẩu vào mã nguồn hay ảnh chụp.

**Thiếu tài khoản:** JUnit đánh dấu TC01 là SKIPPED trước khi khởi tạo trình duyệt. SKIPPED không phải PASS. Không có tài khoản hợp lệ nên chưa xác nhận ca đăng nhập thành công trên web thật. Ca này chờ rời `/Login`, xác nhận vẫn thuộc tên miền UTC, không còn form đăng nhập và có liên kết đăng xuất. Locator đăng xuất là giả định cần đối chiếu sau lần đăng nhập hợp lệ đầu tiên.

Xem trình duyệt khi cần kiểm tra:

```powershell
.\mvnw.cmd "-Dheadless=false" test
```

Nếu Chrome ở vị trí khác, đặt biến môi trường `CHROME_BINARY` tới file chrome.exe.

## Cấu trúc

```text
src/test/java/vn/edu/utc/
  config/TestConfig.java       Đọc cấu hình tài khoản
  pages/BasePage.java          Các thao tác dùng Explicit Wait
  pages/LoginPage.java         Locator và nghiệp vụ đăng nhập
  pages/HomePage.java          Dấu hiệu phiên đã đăng nhập
  tests/BaseTest.java          Chrome, headless, ảnh lỗi, đóng trình duyệt
  tests/LoginTest.java         Hai kịch bản và assertions
docs/TEST-CASES.md             Bước thực hiện và kết quả mong đợi
docs/RESULTS.md                Kết quả kiểm tra thực tế
```

Mỗi ca dùng phiên Chrome mới, không phụ thuộc thứ tự. Locator chỉ nằm trong Page Object. Lỗi test có ảnh trong `target/screenshots/`; báo cáo JUnit ở `target/surefire-reports/`. Hai thư mục này không được đẩy lên GitHub vì ảnh/báo cáo có thể chứa dữ liệu của phiên đăng nhập.

## Nộp bài

Nộp mã nguồn theo yêu cầu LMS trước buổi học tiếp theo. Repo GitHub riêng tư cần cấp quyền cho giảng viên nếu nộp bằng liên kết; có thể tải ZIP mã nguồn từ GitHub rồi nộp LMS. Chưa thực hiện nộp LMS trong tác vụ này.

Tài liệu kỹ thuật: [Selenium Explicit Wait](https://www.selenium.dev/documentation/webdriver/waits/) và [Chrome headless](https://www.selenium.dev/documentation/webdriver/browsers/chrome/).
