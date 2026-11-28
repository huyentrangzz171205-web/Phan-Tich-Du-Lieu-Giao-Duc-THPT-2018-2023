
# QUY TRÌNH XỬ LÝ DỮ LIỆU
## Data Processing Workflow

### 1. Tổng quan quy trình

Dự án sử dụng Python để tạo dữ liệu mô phỏng, HDFS để lưu trữ và Apache Spark để tiền xử lý, truy vấn dữ liệu.

### 2. Các bước thực hiện

#### Bước 1: Tạo dữ liệu
- Sử dụng Python và Faker để tạo dữ liệu mô phỏng học sinh THPT.
- Tạo 10 file CSV, mỗi file khoảng 5 triệu bản ghi.

#### Bước 2: Lưu trữ dữ liệu trên HDFS
- Tạo thư mục `/user/spark/education`.
- Tải các file CSV từ máy cục bộ lên HDFS.
- Kiểm tra danh sách file đã tải lên.
- Gộp các file thành `learning_data.csv` trong thư mục `merged_data`.

#### Bước 3: Đọc dữ liệu bằng Apache Spark
- Đọc file CSV từ HDFS.
- Sử dụng `header = true` để nhận diện tên cột.
- Sử dụng `inferSchema = true` để Spark suy luận kiểu dữ liệu.
- Tạo Temporary View tên `students`.

#### Bước 4: Tiền xử lý dữ liệu
- Kiểm tra cấu trúc dữ liệu bằng `printSchema()`.
- Loại bỏ các dòng tiêu đề CSV bị lặp.
- Chuyển đổi kiểu dữ liệu cho các trường số như Age, GPA và điểm các môn học.
- Tạo lại Temporary View `students` sau khi xử lý.

#### Bước 5: Phân tích dữ liệu
Sử dụng Spark SQL để thực hiện 10 truy vấn phân tích:
- So sánh GPA theo giới tính.
- Thống kê học sinh theo mức học lực.
- So sánh điểm trung bình theo khu vực.
- Thống kê vi phạm kỷ luật theo năm.
- Phân tích GPA theo trình độ học vấn của cha mẹ và điều kiện kinh tế.
- Phân tích GPA theo vai trò câu lạc bộ.
- Thống kê tỷ lệ thành tích câu lạc bộ.
- Phân tích thời gian tự học và mức độ căng thẳng.
- Tìm 5 học sinh có GPA cao nhất.
- So sánh GPA theo nhóm đi muộn.

#### Bước 6: Xuất kết quả
- Ghi kết quả các truy vấn thành các file CSV trên HDFS.
- Sử dụng lệnh `hdfs dfs -get` để tải kết quả về máy cục bộ.

### 3. Công nghệ sử dụng

| Công nghệ | Vai trò |
|---|---|
| Python | Tạo dữ liệu mô phỏng |
| Faker | Sinh dữ liệu |
| CSV | Định dạng dữ liệu |
| HDFS | Lưu trữ dữ liệu phân tán |
| Apache Spark | Tiền xử lý dữ liệu |
| Spark SQL | Truy vấn và phân tích dữ liệu |

### 4. Kết quả quy trình

Hoàn thành quy trình tạo dữ liệu mô phỏng, lưu trữ trên HDFS, tiền xử lý bằng Apache Spark và thực hiện các truy vấn phân tích bằng Spark SQL.
