
// ==========================================
// BIG DATA ANALYTICS - EDUCATION DATASET
// DATA ANALYSIS USING SPARK SQL
// ==========================================

// Luu y:
// Can chay data_processing.scala truoc
// de tao temporary view "students".

// ==========================================
// QUERY 1: GPA AVERAGE BY GENDER
// ==========================================

val df1 = spark.sql("""
  SELECT
    Gender,
    ROUND(AVG(GPA), 2) AS Avg_GPA,
    COUNT(*) AS Student_Count
  FROM students
  GROUP BY Gender
  ORDER BY Gender
""")

df1.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query1_result")

// ==========================================
// QUERY 2: STUDENT COUNT BY PERFORMANCE LEVEL
// ==========================================

val df2 = spark.sql("""
  SELECT
    Performance_Level,
    COUNT(*) AS count
  FROM students
  GROUP BY Performance_Level
  ORDER BY Performance_Level
""")

df2.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query2_result")

// ==========================================
// QUERY 3: AVERAGE SUBJECT SCORES BY REGION
// ==========================================

val df3 = spark.sql("""
  SELECT
    Region,
    ROUND(AVG(Math_Score), 2) AS Avg_Math_Score,
    ROUND(AVG(Literature_Score), 2) AS Avg_Literature_Score,
    ROUND(AVG(English_Score), 2) AS Avg_English_Score
  FROM students
  GROUP BY Region
  ORDER BY Region
""")

df3.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query3_result")

// ==========================================
// QUERY 4: DISCIPLINE VIOLATIONS BY YEAR
// ==========================================

val df4 = spark.sql("""
  SELECT
    Year,
    COUNT(*) AS Violation_Count
  FROM students
  WHERE Discipline_Violation > 0
  GROUP BY Year
  ORDER BY Year
""")

df4.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query4_result")

// ==========================================
// QUERY 5: PARENT EDUCATION AND ECONOMIC STATUS
// ==========================================

val df5 = spark.sql("""
  SELECT
    Parent_Education,
    Economic_Status,
    ROUND(AVG(GPA), 2) AS Avg_GPA
  FROM students
  GROUP BY Parent_Education, Economic_Status
  ORDER BY Economic_Status, Parent_Education
""")

df5.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query5_result")

// ==========================================
// QUERY 6: CLUB ROLE AND GPA
// ==========================================

val df6 = spark.sql("""
  SELECT
    Club_Role,
    ROUND(AVG(GPA), 2) AS Avg_GPA,
    COUNT(*) AS Student_Count
  FROM students
  GROUP BY Club_Role
  ORDER BY Avg_GPA DESC
""")

df6.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query6_result")

// ==========================================
// QUERY 7: CLUB ACHIEVEMENT RATE BY YEAR
// ==========================================

val df7 = spark.sql("""
  SELECT
    Year,
    COUNT(*) AS Total_Students,
    SUM(CASE WHEN Club_Achievement = 'Có' THEN 1 ELSE 0 END) AS Achieved_Count,
    ROUND(
      SUM(CASE WHEN Club_Achievement = 'Có' THEN 1 ELSE 0 END) * 100.0 / COUNT(*),
      2
    ) AS Achievement_Rate
  FROM students
  GROUP BY Year
  ORDER BY Year
""")

df7.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query7_result")

// ==========================================
// QUERY 8: SELF-STUDY HOURS AND STRESS LEVEL
// ==========================================

val df8 = spark.sql("""
  SELECT
    Performance_Level,
    ROUND(AVG(Self_Study_Hours), 2) AS Avg_Self_Study_Hours,
    ROUND(AVG(Stress_Level), 2) AS Avg_Stress_Level
  FROM students
  GROUP BY Performance_Level
  ORDER BY Performance_Level
""")

df8.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query8_result")

// ==========================================
// QUERY 9: TOP 5 STUDENTS BY GPA
// ==========================================

val df9 = spark.sql("""
  SELECT
    Student_ID,
    GPA,
    Performance_Level
  FROM students
  ORDER BY GPA DESC
  LIMIT 5
""")

df9.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query_result")

// ==========================================
// QUERY 10: LATE COUNT AND GPA
// ==========================================

val df10 = spark.sql("""
  SELECT
    CASE
      WHEN Late_Count >= 10 THEN 'Trễ nhiều'
      ELSE 'Trễ ít'
    END AS Late_Group,
    ROUND(AVG(GPA), 2) AS Avg_GPA
  FROM students
  GROUP BY
    CASE
      WHEN Late_Count >= 10 THEN 'Trễ nhiều'
      ELSE 'Trễ ít'
    END
  ORDER BY Late_Group
""")

df10.write
  .option("header", "true")
  .csv("/user/vuxbaro/data/query10_result")
