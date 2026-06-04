Nguyên nhân phí vận chuyển bị tính sai trong các trường hợp cân nặng lẻ (ví dụ 1.5kg) hoặc khoảng cách ở ngưỡng biên (49km, 50km) thường xuất phát từ lỗi logic trong cách xử lý điều kiện và phép tính:

1. Vấn đề với cân nặng lẻ:
    - Hệ thống có thể đang ép kiểu hoặc làm tròn số (ví dụ dùng `int` thay vì `double`), dẫn đến 1.5kg bị tính thành 1kg hoặc 2kg.
    - Một số công thức có thể sử dụng phép chia nguyên (integer division), khiến phần thập phân bị bỏ qua. Điều này làm phí vận chuyển thấp hơn hoặc cao hơn thực tế.

2. Vấn đề với khoảng cách biên:
    - Logic điều kiện có thể viết sai, ví dụ dùng `<` thay vì `<=`, hoặc ngược lại. Khi đó khoảng cách đúng bằng ngưỡng (50km) không rơi vào nhóm nào hoặc bị tính sai nhóm.
    - Có khả năng các khoảng cách được phân lớp không liên tục, tạo ra “khoảng trống” hoặc “chồng lấn” ở biên (ví dụ 49km tính một mức, 50km lại không khớp điều kiện nào).

Tóm lại, lỗi nằm ở việc xử lý kiểu dữ liệu và điều kiện biên trong biểu thức tính phí. Cần kiểm tra lại cách khai báo biến (double vs int), cách làm tròn số, và đảm bảo các điều kiện phân loại khoảng cách được viết chặt chẽ, liên tục, không bỏ sót hoặc chồng lấn.