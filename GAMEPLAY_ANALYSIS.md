# Phân tích video gameplay — Blossom Blast Saga

Nguồn: video màn chơi do người dùng cung cấp (`1000035969.mp4`).

## Quan sát trực tiếp
- Thời lượng video: khoảng 23,77 giây; tốc độ khoảng 59,5 fps.
- Khung đầu: 3.720 điểm, còn 6 lượt, mốc huy chương hiển thị 13.000.
- Trong vài giây đầu, bộ đếm lượt giảm từ 6 xuống 5.
- Điểm tiếp tục tăng theo thời gian trong khi số lượt vẫn là 5: đây là dấu hiệu một nước đi có thể tạo nhiều đợt nở hoa/chuỗi phản ứng liên tiếp.
- Các mốc điểm nhìn thấy gần đúng: 4.040 (4s), 4.540 (6s), 5.390 (8s), 6.250 (10s), 7.2k (12s), 8.770 (14s), 10.150 (16s), 11.690 (18s), 13.840 (20s), 14.300 (22s).
- Cuối video hiển thị thông báo “Flower power!” và điểm 14.300, vượt mốc 13.000.

## Hệ quả thiết kế cho AI
1. Không được đánh giá nước đi chỉ bằng điểm tức thời ngay sau thao tác.
2. Sau mỗi lần vuốt, AI phải chờ hoạt ảnh và phản ứng dây chuyền kết thúc, rồi mới đọc điểm/lượt và phân tích trạng thái bàn mới.
3. Cần mô hình hóa trạng thái hoa theo ô lục giác, loại hoa, giai đoạn nở và các ô trống/đã biến đổi.
4. Bộ giải cần chấm điểm nước đi theo tổng lợi ích sau khi chuỗi phản ứng ổn định, không chỉ theo số hoa nối ban đầu.
5. Bộ tự động thao tác cần có giới hạn thời gian chờ, phát hiện màn thắng/thua và nút dừng do người dùng điều khiển.

## Những gì video chưa chứng minh
- Đường vuốt ban đầu không thể xác định chắc chắn từ các khung tổng quan đã trích.
- Chưa đủ dữ liệu để suy ra chính xác quy tắc mọi loại hoa, mọi cấp độ nở, hoặc cách tạo đường nối hợp lệ.
- Đây là một video hoàn thành màn chơi, không phải bộ dữ liệu huấn luyện đầy đủ cho mọi màn.

## Bước kỹ thuật kế tiếp
Thu thập thêm video/ảnh có con trỏ chạm hoặc thao tác vuốt nhìn rõ, đồng thời lấy các khung hình trước và sau mỗi nước đi. Dùng chúng để hiệu chỉnh bộ dựng bản đồ lục giác, nhận diện trạng thái hoa và mô phỏng chuỗi phản ứng trước khi cho phép auto-touch.
