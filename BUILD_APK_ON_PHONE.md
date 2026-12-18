# Build APK chỉ bằng điện thoại

## Cách làm bằng GitHub (không cần PC)
1. Mở Chrome trên điện thoại, vào https://github.com và đăng nhập hoặc tạo tài khoản.
2. Tạo repository mới, ví dụ `BlossomBlastAI` (có thể để Private).
3. Tải lên toàn bộ nội dung thư mục dự án trong ZIP này, giữ nguyên cấu trúc, gồm cả thư mục ẩn `.github/workflows`.
   - Nếu giao diện web điện thoại không tải được thư mục: giải nén ZIP bằng ứng dụng quản lý tệp, sau đó dùng GitHub web ở chế độ Trang web cho máy tính để upload nhiều tệp/thư mục; hoặc dùng ứng dụng GitHub-compatible như Git client.
4. Sau khi các tệp nằm trên nhánh `main`, mở tab **Actions** của repository.
5. Chọn workflow **Build Android APK**. Nếu chưa tự chạy, nhấn **Run workflow**.
6. Chờ job màu xanh hoàn tất. Mở lần chạy mới nhất, kéo xuống **Artifacts**, tải `BlossomBlastAI-debug-apk.zip`.
7. Giải nén artifact để lấy `app-debug.apk`, mở APK và cho phép cài ứng dụng từ nguồn này nếu Android hỏi.

## Lưu ý quan trọng
- Workflow chỉ biên dịch bộ khung Android hiện có thành APK debug.
- APK này chưa có bộ nhận diện hoa, thuật toán tìm đường nối đã kiểm chứng hoặc tính năng AI tự vượt màn. Không bật tự động chạm; các tính năng đó cần phát triển và kiểm thử tiếp.
- Không đăng mã nguồn hoặc khóa bí mật lên repository công khai. Private repository được khuyến nghị.
