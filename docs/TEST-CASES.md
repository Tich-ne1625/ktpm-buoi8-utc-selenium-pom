# Hai kịch bản theo yêu cầu trang 63

## TC01 — Đăng nhập thành công

Điều kiện: tài khoản Văn phòng điện tử UTC hợp lệ, không phải chỉ tài khoản Google SSO. Có UTC_USER và UTC_PASS trong môi trường hoặc `.env`.

1. Mở Chrome headless mới và truy cập trang Login của UTC.
2. Chờ ô username, userpwd và nút đăng nhập hiển thị.
3. Nhập tài khoản hợp lệ và bấm đăng nhập.
4. Chờ URL rời `/Login` và form đăng nhập biến mất.
5. Kiểm tra tên miền vẫn là UTC và liên kết đăng xuất hiển thị.

Kết quả mong đợi: vào trang dành cho người đã đăng nhập. Không dùng việc rời URL làm bằng chứng duy nhất. Locator liên kết đăng xuất cần được xác nhận khi có tài khoản.

## TC02 — Bỏ trống mật khẩu

Điều kiện: truy cập được website; không cần tài khoản thật. Dữ liệu username giả chỉ để vượt điều kiện tên đăng nhập trống; không thử đoán mật khẩu.

1. Mở Chrome headless mới, truy cập trang Login.
2. Nhập username `utc_buoi8_validation_test`.
3. Để mật khẩu rỗng và bấm đăng nhập.
4. Dùng Explicit Wait chờ `form .error` có thông báo lỗi.
5. Kiểm tra thông báo đúng `Bạn chưa nhập mật khẩu`, URL vẫn ở `/Login` và form còn hiển thị.

Kết quả mong đợi: hệ thống từ chối đăng nhập và hiển thị lỗi mật khẩu trống. Trang thực tế không có HTML `required`; đây là validation phía máy chủ sau submit.
