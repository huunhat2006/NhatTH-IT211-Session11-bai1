Phân tích logic lỗi

Lỗi tính phí cân nặng với số lẻ
Code hiện tại:weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);
Vấn đề
Business rule ghi rõ:"Mỗi kg tiếp theo (hoặc phân số của kg) tính thêm 10.000"
Nhưng trong code:Math.floor(weightKg - 1)
Math.floor() làm tròn xuống gây thiếu phí.

Dùng Math.floor()

Lỗi logic khoảng cách ở ngưỡng biên
Code hiện tại:
if (distanceKm < 10) {
distanceFee = 0;
} else if (distanceKm < 50) {
distanceFee = distanceKm * 5000;
} else {
distanceFee = distanceKm * 4000;
}
Vấn đề
Business rule:
10km → dưới 50km: 5000/km
từ 50km trở lên: 4000/km

Code đúng điều kiện biên.
Nhưng logic thực tế có vấn đề:
Nguyên nhân
Phí đang tính toàn bộ quãng đường theo rate mới.
Trong thực tế phải chia bậc