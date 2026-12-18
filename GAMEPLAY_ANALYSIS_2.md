# Phân tích video gameplay thứ hai — Blossom Blast Saga

Nguồn: video `1000035970.mp4` do người dùng cung cấp.

## Thông tin video
- Thời lượng khoảng 43,14 giây, khoảng 61,2 fps.
- Đây là một màn chơi khác với ảnh/video trước.
- Khung đầu: 0 điểm, 15 lượt, mục tiêu 8.000 điểm.
- Cuối video: 7.730 điểm, còn 9 lượt; video dừng trước khi xác nhận thắng màn.

## Tiến trình đọc được từ các khung hình
| Thời điểm xấp xỉ | Điểm | Lượt còn lại |
|---:|---:|---:|
| 0 giây | 0 | 15 |
| 6 giây | 240 | 14 |
| 12 giây | 560 | 13 |
| 18 giây | 1.020 | 12 |
| 21 giây | 1.260 | 11 |
| 24 giây | 1.570 | 10 |
| 27 giây | 2.920 | 10 |
| 30 giây | 5.080 | 10 |
| 33–36 giây | 6.630 | 10 |
| 39 giây | 7.080 | 9 |
| 43 giây | 7.730 | 9 |

Các con số là đọc từ khung hình mẫu, có thể lệch nhẹ do hiệu ứng chuyển động/hiển thị.

## Quan sát hữu ích cho thiết kế AI
- Bàn chơi được bố trí thành hai cụm hoa tách nhau bởi vùng trống ở giữa; cấu trúc không phải lưới chữ nhật đều.
- Có các lần điểm tăng mạnh sau khi lượt đã giảm, phù hợp với việc chờ hiệu ứng nở hoa và chuỗi phản ứng kết thúc trước khi đọc trạng thái mới.
- Video cho thấy các hiệu ứng hoa lớn (ví dụ hoa hướng dương/hoa hồng) có thể xuất hiện trong quá trình chơi; bộ nhận diện cần phân biệt hoa thường, hoa đang hoạt ảnh và hiệu ứng che phủ.
- Mốc mục tiêu và số lượt phải được OCR/nhận diện riêng theo từng màn, không cố định 13.000 hoặc 8.000.

## Giới hạn
- Không thấy rõ chỉ báo chạm/ngón tay hoặc đường vuốt trong bản ghi; do đó không thể xác định chắc chắn đường nối chính xác từ video này.
- Video kết thúc ở 7.730/8.000, nên không chứng minh màn đã hoàn thành.
- Khung hình mẫu không đủ để suy ra toàn bộ luật chuyển trạng thái của từng loại hoa.

## Điều chỉnh yêu cầu kỹ thuật
1. OCR vùng HUD để đọc điểm, lượt còn lại và mục tiêu cho từng màn.
2. Phân đoạn hai cụm bàn hoa và ánh xạ các bông theo tọa độ thực tế, thay vì áp dụng lưới chữ nhật.
3. Phát hiện và bỏ qua khung hình có hoạt ảnh/hiệu ứng che hoa.
4. Sau mỗi thao tác, đợi bàn ổn định; đọc lại HUD và bàn hoa.
5. Cần thêm bản ghi có hiển thị điểm chạm hoặc thao tác vuốt rõ để xác thực thuật toán đường nối. Không bật auto-touch khi chưa xác thực bộ giải.
