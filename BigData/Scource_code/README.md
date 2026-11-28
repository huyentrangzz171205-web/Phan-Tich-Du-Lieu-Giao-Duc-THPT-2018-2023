# Source Code – Big Data Analytics

Thư mục lưu trữ mã nguồn phục vụ dự án phân tích dữ liệu học sinh THPT giai đoạn 2018–2023 với quy mô 50 triệu bản ghi.

## 1. Công nghệ sử dụng

- **Bash / HDFS CLI:** Quản lý và lưu trữ dữ liệu trên HDFS.
- **Scala:** Xử lý dữ liệu bằng Apache Spark.
- **Spark SQL:** Truy vấn và phân tích dữ liệu.

## 2. Cấu trúc thư mục

```text
Source_code/
│
├── 01_HDFS/
│   └── hdfs_commands.sh
│
├── 02_Spark/
│   └── data_processing.scala
│
├── 03_Analysis/
│   └── analysis_queries.scala
│
└── README.md
```

## 3. Mô tả các file mã nguồn

### 3.1. HDFS – hdfs_commands.sh

Chứa các lệnh thực hiện:

- Tạo thư mục lưu trữ dữ liệu trên HDFS.
- Đưa các file CSV từ máy cục bộ lên HDFS.
- Kiểm tra dữ liệu đã tải lên.
- Tạo thư mục chứa dữ liệu sau khi gộp.
- Gộp các file dữ liệu thành một file CSV.
- Kiểm tra file dữ liệu sau khi gộp.

### 3.2. Spark – data_processing.scala

Sử dụng Apache Spark và Scala để:

- Đọc dữ liệu CSV từ HDFS.
- Kiểm tra cấu trúc và kiểu dữ liệu.
- Tạo temporary view.
- Loại bỏ các dòng tiêu đề bị lặp.
- Ép kiểu dữ liệu cho các cột cần thiết.
- Tạo lại temporary view `students` sau khi xử lý.

### 3.3. Data Analysis – analysis_queries.scala

Sử dụng Spark SQL để thực hiện 10 truy vấn phân tích:

1. So sánh GPA trung bình theo giới tính.
2. Thống kê số lượng học sinh theo mức học lực.
3. So sánh điểm trung bình các môn theo khu vực.
4. Thống kê số học sinh vi phạm kỷ luật theo năm.
5. Phân tích GPA theo trình độ học vấn của cha mẹ và điều kiện kinh tế.
6. Phân tích GPA theo vai trò trong câu lạc bộ.
7. Thống kê tỷ lệ đạt thành tích câu lạc bộ theo năm.
8. Phân tích thời gian tự học và mức độ căng thẳng theo học lực.
9. Tìm 5 học sinh có GPA cao nhất.
10. Phân tích GPA theo số lần đi học muộn.

## 4. Thứ tự thực hiện

1. Sử dụng các lệnh trong `hdfs_commands.sh` để chuẩn bị và lưu trữ dữ liệu trên HDFS.
2. Chạy `data_processing.scala` trong môi trường Spark để đọc và làm sạch dữ liệu.
3. Chạy `analysis_queries.scala` sau khi đã tạo temporary view `students`.
4. Kiểm tra các kết quả truy vấn được xuất ra HDFS.

## 5. Lưu ý

- Cần cấu hình Hadoop HDFS và Apache Spark trước khi thực hiện.
- Đường dẫn dữ liệu đầu vào và đầu ra cần phù hợp với môi trường chạy thực tế.
- File `analysis_queries.scala` phụ thuộc vào temporary view `students` được tạo trong quá trình xử lý dữ liệu.
- Các file mã nguồn được tổ chức lại từ nội dung thực hiện dự án.