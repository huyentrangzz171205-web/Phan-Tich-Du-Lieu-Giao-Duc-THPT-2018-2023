
// ==========================================
// BIG DATA ANALYTICS - EDUCATION DATASET
// DATA PROCESSING USING APACHE SPARK
// ==========================================

// Import Spark implicits
import spark.implicits._

// ==========================================
// 1. READ CSV DATA FROM HDFS
// ==========================================

val rawDF = spark.read
  .option("header", "true")
  .option("inferSchema", "true")
  .csv("hdfs:///user/spark/education/merged_data/learning_data.csv")

// ==========================================
// 2. CREATE TEMPORARY VIEW
// ==========================================

rawDF.createOrReplaceTempView("students")

// ==========================================
// 3. CHECK DATA SCHEMA
// ==========================================

rawDF.printSchema()

// ==========================================
// 4. REMOVE DUPLICATE HEADER ROWS
// ==========================================

val columnNames = rawDF.columns

val cleanedDF = rawDF.filter(row =>
  !columnNames.exists(col => row.getAs[String](col) == col)
)

// ==========================================
// 5. CAST DATA TYPES
// ==========================================

val castedDF = cleanedDF
  .withColumn("Age", $"Age".cast("int"))
  .withColumn("Math_Score", $"Math_Score".cast("double"))
  .withColumn("Literature_Score", $"Literature_Score".cast("double"))
  .withColumn("English_Score", $"English_Score".cast("double"))
  .withColumn("GPA", $"GPA".cast("double"))
  .withColumn("Absences_With_Leave", $"Absences_With_Leave".cast("int"))
  .withColumn("Absences_Without_Leave", $"Absences_Without_Leave".cast("int"))
  .withColumn("Late_Count", $"Late_Count".cast("int"))
  .withColumn("Discipline_Violation", $"Discipline_Violation".cast("int"))
  .withColumn("Interest_Level", $"Interest_Level".cast("int"))
  .withColumn("Self_Study_Hours", $"Self_Study_Hours".cast("double"))
  .withColumn("Stress_Level", $"Stress_Level".cast("double"))

// ==========================================
// 6. CREATE SQL VIEW AFTER DATA CLEANING
// ==========================================

castedDF.createOrReplaceTempView("students")
