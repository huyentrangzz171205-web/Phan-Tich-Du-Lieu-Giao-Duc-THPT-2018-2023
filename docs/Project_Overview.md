
# TỔNG QUAN DỰ ÁN
## Phân tích dữ liệu giáo dục THPT Việt Nam (2018–2023)

### 1. Giới thiệu
Dự án thực hiện xây dựng bộ dữ liệu mô phỏng học sinh THPT Việt Nam trong giai đoạn 2018–2023, phục vụ thực hành lưu trữ, tiền xử lý và phân tích dữ liệu quy mô lớn.

### 2. Mục tiêu
- Xây dựng bộ dữ liệu mô phỏng học sinh THPT.
- Thực hành lưu trữ dữ liệu trên hệ thống HDFS.
- Tiền xử lý dữ liệu bằng Apache Spark.
- Khai thác dữ liệu để thực hiện các thống kê và phân tích giáo dục.

### 3. Quy mô dữ liệu
- Số lượng file CSV: 10.
- Số bản ghi mỗi file: khoảng 5 triệu.
- Tổng số bản ghi: khoảng 50 triệu.
- Dữ liệu được tổng hợp thành file learning_data.csv.

### 4. Công nghệ sử dụng
- Python: Tạo dữ liệu mô phỏng.
- Faker: Hỗ trợ sinh dữ liệu.
- HDFS: Lưu trữ dữ liệu phân tán.
- Apache Spark: Tiền xử lý và xử lý dữ liệu.

### 5. Công việc thực hiện
- Xây dựng script Python tạo dữ liệu.
- Tổng hợp các file CSV.
- Tải dữ liệu lên HDFS.
- Sử dụng Spark làm sạch dữ liệu, xử lý các dòng tiêu đề lặp và chuyển đổi kiểu dữ liệu.

### 6. Kết quả
Xây dựng được bộ dữ liệu mô phỏng quy mô khoảng 50 triệu bản ghi, phục vụ thực hành xử lý dữ liệu lớn bằng hệ sinh thái Hadoop và Spark.
