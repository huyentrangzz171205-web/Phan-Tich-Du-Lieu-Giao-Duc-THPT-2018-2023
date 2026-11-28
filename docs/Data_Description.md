
# MÔ TẢ DỮ LIỆU (DATA DESCRIPTION)

## 1. Tổng quan

Bộ dữ liệu mô phỏng thông tin học sinh THPT Việt Nam trong giai đoạn 2018–2023, được sử dụng để thực hành lưu trữ, tiền xử lý và phân tích dữ liệu quy mô lớn bằng hệ sinh thái Hadoop và Apache Spark.

Dữ liệu bao gồm thông tin cá nhân, hoàn cảnh gia đình, kết quả học tập, chuyên cần, hoạt động ngoại khóa và các yếu tố liên quan đến quá trình học tập của học sinh.

## 2. Quy mô dữ liệu

- Số lượng file CSV ban đầu: 10.
- Số bản ghi mỗi file: khoảng 5 triệu.
- Tổng số bản ghi: khoảng 50 triệu.
- File dữ liệu sau khi tổng hợp: `learning_data.csv`.
- Định dạng: CSV.

## 3. Cấu trúc dữ liệu

Bộ dữ liệu gồm 23 trường thông tin, được chia thành 6 nhóm:

### 3.1. Thông tin học sinh

| Tên trường | Kiểu dữ liệu sau xử lý | Ý nghĩa |
|---|---|---|
| Student_ID | String | Mã định danh học sinh |
| Year | String | Năm học |
| Age | Integer | Độ tuổi học sinh |
| Gender | String | Giới tính |
 
### 3.2. Thông tin hoàn cảnh gia đình

| Tên trường | Kiểu dữ liệu sau xử lý | Ý nghĩa |
|---|---|---|
| Region | String | Khu vực sinh sống |
| Economic_Status | String | Tình trạng kinh tế gia đình |
| Parent_Education | String | Trình độ học vấn của cha mẹ |

### 3.3. Kết quả học tập

| Tên trường | Kiểu dữ liệu sau xử lý | Ý nghĩa |
|---|---|---|
| Math_Score | Double | Điểm môn Toán |
| Literature_Score | Double | Điểm môn Ngữ văn |
| English_Score | Double | Điểm môn Tiếng Anh |
| GPA | Double | Điểm trung bình học tập |
| Performance_Level | String | Mức xếp loại học lực |

### 3.4. Chuyên cần và kỷ luật

| Tên trường | Kiểu dữ liệu sau xử lý | Ý nghĩa |
|---|---|---|
| Absences_With_Leave | Integer | Số buổi nghỉ có phép |
| Absences_Without_Leave | Integer | Số buổi nghỉ không phép |
| Late_Count | Integer | Số lần đi muộn |
| Discipline_Violation | Integer | Số lần vi phạm kỷ luật |

### 3.5. Hoạt động ngoại khóa

| Tên trường | Kiểu dữ liệu sau xử lý | Ý nghĩa |
|---|---|---|
| Club | String | Câu lạc bộ tham gia |
| Club_Role | String | Vai trò trong câu lạc bộ |
| Club_Achievement | String | Thông tin thành tích câu lạc bộ |

### 3.6. Tâm lý và tự học

| Tên trường | Kiểu dữ liệu sau xử lý | Ý nghĩa |
|---|---|---|
| Interest_Level | Integer | Mức độ quan tâm |
| Self_Study_Hours | Double | Thời lượng tự học |
| Stress_Level | Double | Mức độ căng thẳng |

## 4. Kiểu dữ liệu trước và sau tiền xử lý

Khi đọc dữ liệu từ HDFS bằng Apache Spark, chương trình sử dụng:

- `header = true`: Xác định dòng đầu tiên là tên các cột.
- `inferSchema = true`: Yêu cầu Spark suy luận kiểu dữ liệu.

Theo kết quả `printSchema()` trong mã nguồn, các trường ban đầu đều được đọc dưới dạng String.

Sau đó, thực hiện chuyển đổi kiểu dữ liệu:

| Kiểu dữ liệu | Các trường |
|---|---|
| Integer | Age, Absences_With_Leave, Absences_Without_Leave, Late_Count, Discipline_Violation, Interest_Level |
| Double | Math_Score, Literature_Score, English_Score, GPA, Self_Study_Hours, Stress_Level |
| String | Các trường còn lại |

## 5. Các nhóm dữ liệu phục vụ phân tích

Bộ dữ liệu được sử dụng để thực hiện các nội dung phân tích:

- So sánh điểm GPA trung bình theo giới tính.
- Thống kê số lượng học sinh theo mức học lực.
- So sánh điểm trung bình các môn theo khu vực.
- Thống kê số lượng vi phạm kỷ luật theo năm.
- Phân tích mối liên hệ giữa trình độ học vấn của cha mẹ, điều kiện kinh tế và GPA.
- Phân tích GPA theo vai trò trong câu lạc bộ.
- Thống kê tỷ lệ học sinh đạt thành tích câu lạc bộ theo năm.
- So sánh thời lượng tự học và mức độ căng thẳng theo học lực.
- Xác định 5 học sinh có GPA cao nhất.
- So sánh GPA giữa các nhóm học sinh đi muộn nhiều và ít.

## 6. Lưu ý

- Đây là bộ dữ liệu mô phỏng phục vụ mục đích học tập và thực hành phân tích dữ liệu.
- Ý nghĩa các trường được mô tả theo tên cột và cách sử dụng trong mã nguồn.
- Kiểu dữ liệu được ghi nhận dựa trên quá trình đọc và ép kiểu bằng Apache Spark.
- Tài liệu không khẳng định các giá trị phân loại, đơn vị đo hoặc quy tắc đánh giá khi chưa có dữ liệu gốc để đối chiếu.
