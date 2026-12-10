# Kết quả kiểm tra

Ngày thực hiện: 10/12/2026 (Asia/Bangkok).

- Đã đọc yêu cầu bài nộp ở trang 63/67 của `buoi8.pdf`.
- Đã đọc HTML trang Login UTC và xác nhận locator username, userpwd, input.submit_login.
- Gửi một yêu cầu mật khẩu trống tới website thực tế: nhận `form .error` có nội dung `Bạn chưa nhập mật khẩu`.
- Đã chạy Java Selenium + JUnit 5 trên Chrome 158 ở chế độ `--headless=new`, dùng ChromeDriver do Selenium Manager tìm/tải.
- Lệnh kiểm tra trong môi trường thực hiện: `.\.tools\apache-maven-3.9.9\bin\mvn.cmd -Dmaven.repo.local=.tools/m2 test` (tương đương `mvnw.cmd test`, chỉ khác nơi cài Maven và bộ nhớ đệm).
- **TC02: PASS** trên website UTC thực tế: hiển thị chính xác `Bạn chưa nhập mật khẩu`, còn ở `/Login` và form đăng nhập vẫn hiển thị.
- Tổng kết JUnit: **2 tests, 0 failures, 0 errors, 1 skipped**. Maven báo **BUILD SUCCESS**. Một ca bỏ qua không đồng nghĩa đã kiểm chứng đủ hai ca.
- Maven Wrapper đã được tạo thành công, sử dụng Maven 3.9.9; JDK biên dịch thực tế là 25, cấu hình target Java 17.
- Selenium 4.27.0 có cảnh báo không có CDP tương ứng Chrome 158; ca này dùng giao thức WebDriver thông thường, không dùng CDP, và đã chạy thành công.
- TC01: chưa chạy xác nhận, người dùng không có tài khoản hợp lệ. Đây không phải kết quả PASS. Locator liên kết đăng xuất chưa được đối chiếu trên phiên thật.
