# Big Data Analytics – Education Dataset

## 1. Giới thiệu dự án

Dự án thực hiện lưu trữ, xử lý và phân tích dữ liệu học sinh THPT giai đoạn 2018–2023 với quy mô 50 triệu bản ghi.

Mục tiêu là ứng dụng công nghệ Big Data để xử lý tập dữ liệu lớn và khai thác các thông tin liên quan đến kết quả học tập, điều kiện kinh tế, hoạt động ngoại khóa và ý thức học tập của học sinh.

**Lưu ý:** Dữ liệu được tạo lập bằng phương pháp mô phỏng phục vụ mục đích học tập.

## 2. Công nghệ sử dụng

- **Python:** Tạo dữ liệu mô phỏng.
- **Hadoop HDFS:** Lưu trữ dữ liệu phân tán.
- **Apache Spark:** Đọc, làm sạch và xử lý dữ liệu.
- **Spark SQL:** Thực hiện các truy vấn phân tích.
- **Tableau:** Trực quan hóa kết quả phân tích.

## 3. Quy mô dữ liệu

- Số lượng bản ghi: 50 triệu.
- Thời gian dữ liệu: 2018–2023.
- Định dạng dữ liệu: CSV.
- Số lượng file dữ liệu ban đầu: 10 file, mỗi file 5 triệu dòng.

## 4. Quy trình thực hiện

1. Sử dụng Python tạo dữ liệu mô phỏng học sinh THPT.
2. Đưa dữ liệu lên hệ thống HDFS.
3. Sử dụng Apache Spark đọc dữ liệu từ HDFS.
4. Làm sạch dữ liệu, loại bỏ các dòng tiêu đề lặp và xử lý kiểu dữ liệu.
5. Sử dụng Spark SQL thực hiện các truy vấn phân tích.
6. Sử dụng Tableau trực quan hóa kết quả.

## 5. Nội dung phân tích

Một số nội dung phân tích chính:

- So sánh điểm GPA trung bình giữa học sinh nam và nữ.
- Thống kê số lượng học sinh theo mức học lực.
- So sánh kết quả học tập giữa khu vực thành thị và nông thôn.
- Phân tích tình hình vi phạm kỷ luật theo năm.
- Phân tích mối quan hệ giữa trình độ học vấn của cha mẹ và GPA.
- Đánh giá mối liên hệ giữa hoạt động ngoại khóa và kết quả học tập.
- Phân tích tỷ lệ đạt thành tích câu lạc bộ theo năm.
- Phân tích mối quan hệ giữa thời gian tự học, mức độ căng thẳng và học lực.
- Tìm kiếm 5 học sinh có GPA cao nhất.
- Phân tích mối quan hệ giữa số lần đi học trễ và GPA.

## 6. Minh chứng dự án

### HDFS – Lưu trữ dữ liệu

![HDFS Upload](images/hdfs/hdfs_upload.png)

![HDFS Data Check](images/hdfs/hdfs_data_check.png)

### Spark – Xử lý dữ liệu

![Spark Read HDFS](images/spark/spark_read_hdfs.png)

![Spark Check Data](images/spark/spark_check_data.png)

![Spark Clean Header](images/spark/spark_clean_header.png)

![Spark Cast Data](images/spark/spark_cast_data.png)

### Data Analysis – Kết quả phân tích

![GPA by Gender](images/analysis/analysis_gpa_by_gender.png)

![Performance Level](images/analysis/analysis_performance_level.png)

![GPA by Region](images/analysis/analysis_gpa_by_region.png)

![Club Achievement](images/analysis/analysis_club_achievement.png)

![Study and Stress](images/analysis/analysis_study_stress.png)

![Top 5 Students](images/analysis/analysis_top5_students.png)

## 7. Kết quả đạt được

- Thực hành quy trình lưu trữ dữ liệu lớn trên HDFS.
- Sử dụng Apache Spark để xử lý tập dữ liệu quy mô lớn.
- Thực hiện các truy vấn phân tích bằng Spark SQL.
- Trực quan hóa dữ liệu bằng Tableau.
- Rèn luyện kỹ năng xử lý và phân tích dữ liệu.

---

**Project:** Big Data Analytics – Education Dataset  
**Domain:** Education