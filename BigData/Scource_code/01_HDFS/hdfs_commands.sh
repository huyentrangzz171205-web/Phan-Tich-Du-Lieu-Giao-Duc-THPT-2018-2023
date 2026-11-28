
#!/bin/bash

# ==========================================
# 1. TAO THU MUC LUU TRU TREN HDFS
# ==========================================

hdfs dfs -mkdir -p /user/spark/education

# ==========================================
# 2. UPLOAD DU LIEU TU MAY CUC BO LEN HDFS
# ==========================================

hdfs dfs -put /mnt/d/bigdata/data/* /user/spark/education

# ==========================================
# 3. KIEM TRA CAC FILE DA UPLOAD
# ==========================================

hdfs dfs -ls /user/spark/education

# ==========================================
# 4. TAO THU MUC CHUA FILE DU LIEU GOP
# ==========================================

hdfs dfs -mkdir -p /user/spark/education/merged_data

hdfs dfs -chmod -R 755 /user/spark/education/merged_data

# ==========================================
# 5. GOP CAC FILE DU LIEU
# ==========================================

hdfs dfs -cat /user/spark/education/student_part* | hdfs dfs -put - /user/spark/education/merged_data/learning_data.csv

# ==========================================
# 6. KIEM TRA FILE DA GOP
# ==========================================

hdfs dfs -ls /user/spark/education/merged_data

# Dem so dong du lieu
hdfs dfs -cat /user/spark/education/merged_data/learning_data.csv | wc -l
