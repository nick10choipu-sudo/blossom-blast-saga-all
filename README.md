# Blossom Blast AI — Android starter 0.3.0

Dự án Android Kotlin dành cho thiết bị mục tiêu Vivo V2425A. Đây là **bản nền tảng có thể build APK bằng GitHub Actions**, chưa phải AI tự chơi hoàn chỉnh.

## Build APK trực tiếp bằng GitHub

> Quan trọng: Khi giải nén ZIP, mở thư mục `BlossomBlastAI`. Hãy tải **toàn bộ nội dung bên trong thư mục này** lên thư mục gốc (root) của repository GitHub. Không tải nguyên thư mục `BlossomBlastAI` lồng vào repository, nếu không GitHub sẽ không nhận workflow ở `.github/workflows`.

1. Tạo repository GitHub mới, ví dụ `BlossomBlastAI`.
2. Tải ZIP này về điện thoại và giải nén.
3. Mở thư mục `BlossomBlastAI` vừa giải nén.
4. Tải tất cả file và thư mục bên trong lên root của repository. Phải nhìn thấy `settings.gradle.kts`, `app/` và `.github/` ngay tại trang chính của repository.
5. Vào tab **Actions** và chọn **Build Android APK**.
6. Nhấn **Run workflow** (hoặc đợi workflow tự chạy sau khi push lên `main`/`master`).
7. Khi job có dấu tick xanh, mở lần chạy đó, kéo xuống **Artifacts**, tải `BlossomBlastAI-debug-apk`.
8. Giải nén artifact và cài `app-debug.apk` trên điện thoại. Nếu Android hỏi, cho phép cài ứng dụng từ nguồn này.

## Build cục bộ bằng Android Studio

- JDK 17
- Android SDK Platform 35
- Android Build Tools 35.0.0
- Gradle 8.9 (workflow GitHub tự cài Gradle 8.9)

Lệnh build: `gradle --no-daemon clean assembleDebug`

APK: `app/build/outputs/apk/debug/app-debug.apk`

## Chức năng hiện có

- Ứng dụng Android Kotlin với giao diện tối.
- Màn hình trạng thái dịch vụ Trợ năng.
- Nút mở cài đặt Trợ năng và kiểm tra trạng thái.
- Accessibility Service được khai báo để có thể nhận sự kiện, chụp màn hình và gửi cử chỉ khi được người dùng cho phép.

## Chưa triển khai — cần nói rõ

- Chưa có nhận diện bàn chơi/hoa của Blossom Blast Saga.
- Chưa có thuật toán giải nước đi.
- Chưa có AI phân tích màn chơi.
- Chưa có luồng tự chơi hoàn chỉnh.

Vì vậy APK build thành công hiện tại chỉ là **ứng dụng nền tảng**, không tự vượt màn. Không có cách biến phần khai báo Trợ năng thành AI tự chơi nếu chưa xây dựng và kiểm thử các thành phần nhận diện + giải bàn chơi.

## Quyền và an toàn

Dịch vụ Trợ năng chỉ hoạt động sau khi người dùng tự bật trong cài đặt Android. Ứng dụng không sửa đổi APK game, không truy cập máy chủ game và không vượt qua thanh toán hoặc cơ chế bảo mật.
