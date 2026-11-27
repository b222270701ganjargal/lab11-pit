
# Лаборатори №11 — PIT Mutation Testing

**Хичээл:** Программ хангамжийн чанарын баталгаа, туршилт  
**Сэдэв:** Mutation Testing — JUnit 5, JaCoCo, PIT  
**Оюутны нэр, код:** Г.Ганжаргал , B222270701

## 1. Зорилго

PIT Mutation Testing ашиглан JUnit тестүүдийн чанарыг үнэлэх, амьд үлдсэн мутантуудыг илрүүлэх, тестүүдийг сайжруулж mutation score-ийг нэмэгдүүлэх.

## 2. Ашигласан технологи

- Java 17
- Maven
- JUnit 5
- JaCoCo 0.8.12
- PIT Mutation Testing
- Visual Studio Code
- Git

## 3. Туршилтад ашигласан класс

`ScholarshipCalculator.java` нь дараах 3 функцтэй.

1. `letterGrade(double score)` — 0–100 оноог A, B, C, D, F үнэлгээнд хөрвүүлнэ.
2. `gpa(double[] scores)` — үнэлгээний голч дүнг тооцоолно.
3. `scholarship(double gpa, int credits, boolean hasViolation)` — голч дүн, кредит, сахилгын зөрчлөөс хамааран тэтгэлгийн оноо тооцоолно.

Үндсэн `ScholarshipCalculator.java` кодыг өөрчлөөгүй. Зөвхөн JUnit тестүүдийг сайжруулсан.

## 4. Эхний туршилт — Baseline

Эхний хувилбар 6 JUnit тесттэй байсан.

Maven-ийн үр дүн:

- Tests run: 6
- Failures: 0
- Errors: 0
- BUILD SUCCESS

JaCoCo:

- Line Coverage: 25/25 = 100%
- Branch Coverage: 38/41 = 92.7%

PIT:

- Generated mutations: 63
- KILLED: 17
- SURVIVED: 46
- Mutation Score: 27%

### Эхний туршилтын дүгнэлт

Line Coverage 100% байсан боловч Mutation Score ердөө 27% байсан.

Шалтгаан нь анхны тестүүдийн зарим нь `assertNotNull()` зэрэг сул шалгалт ашиглаж, функцийн буцаах утгыг яг зөв эсэхээр нь шалгаагүйтэй холбоотой.

Иймээс код ажилласан байх нь тест алдааг илрүүлж чадна гэсэн баталгаа биш.

## 5. PIT тайлангаар илрүүлсэн асуудлууд

### 5.1. letterGrade()

60, 70, 80, 90 онооны заагууд болон A, B, C, D, F үнэлгээний буцах утгыг бүрэн шалгаагүй.

Зарим нөхцөлийг өөрчилсөн болон буцах утгыг хоосон мөр болгосон мутантууд амьд үлдсэн.

### 5.2. gpa()

A, B, C, D, F үнэлгээ бүрийн GPA оноо болон дундаж тооцоолол хангалттай шалгагдаагүй.

Арифметик үйлдлийг өөрчилсөн болон буцах утгыг 0 болгосон мутантуудын зарим нь амьд үлдсэн.

### 5.3. scholarship()

Дараах тохиолдлуудыг хангалттай шалгаагүй.

- GPA болон кредитийн зааг утгууд
- 100 онооны тэтгэлэг
- 70 онооны тэтгэлэг
- 50 онооны тэтгэлэг
- Тэтгэлэг олгохгүй нөхцөл
- Сахилгын зөрчилтэй болон зөрчилгүй тохиолдол
- Буруу оролтын шалгалт

## 6. Сайжруулсан JUnit тестүүд

`ScholarshipCalculatorTest.java` файлд 3 шинэ тест нэмсэн.

### 6.1. letterGrade_exactBoundaryValues()

`assertEquals()` ашиглан 0, 59.99, 60, 69.99, 70, 79.99, 80, 89.99, 90, 100 утгуудын зөв үнэлгээг шалгасан.

### 6.2. gpa_exactGradePoints()

A, B, C, D, F үнэлгээний GPA оноо болон олон үнэлгээний дундажийг шалгасан.

### 6.3. scholarship_exactBoundaryValues()

100, 70, 50, 0 онооны тэтгэлгийн нөхцөл, GPA ба кредитийн заагууд, сахилгын зөрчил, буруу оролтуудыг шалгасан.

Тестүүдэд `assertEquals()`, `assertThrows()`, `assertAll()` ашигласан.

## 7. Сайжруулсан туршилтын үр дүн

Maven:

- Tests run: 9
- Failures: 0
- Errors: 0
- Skipped: 0
- BUILD SUCCESS

JaCoCo:

- Line Coverage: 25/25 = 100%
- Branch Coverage: 41/41 = 100%

PIT:

- Generated mutations: 63
- KILLED: 63
- SURVIVED: 0
- Mutation Score: 100%

## 8. Үр дүнгийн харьцуулалт

| Үзүүлэлт | Baseline | Improved |
|---|---:|---:|
| JUnit тестийн тоо | 6 | 9 |
| Line Coverage | 100% | 100% |
| Branch Coverage | 92.7% | 100% |
| PIT нийт мутант | 63 | 63 |
| KILLED | 17 | 63 |
| SURVIVED | 46 | 0 |
| Mutation Score | 27% | 100% |

Mutation Score 27%-аас 100% болж, 73 хувийн нэгжээр нэмэгдсэн.

## 9. Ажиллуулах заавар

JUnit болон JaCoCo:

```bash
mvn clean verify
```

PIT Mutation Testing:

```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

Тайлангийн үндсэн файлууд:

- `results/mvn-verify-baseline.txt`
- `results/jacoco-baseline.csv`
- `results/pit-baseline.txt`
- `results/pit-report-baseline/`
- `results/mvn-verify-improved.txt`
- `results/jacoco-improved.csv`
- `results/pit-improved.txt`
- `results/pit-report-improved/`

## 10. Дүгнэлт

Энэхүү лабораторийн ажлаар PIT Mutation Testing ашиглан тестийн чанарыг шинжилсэн.

Анхны 6 тест бүх мөрийг ажиллуулсан боловч 63 мутантаас зөвхөн 17-г илрүүлсэн.

Үүний дараа зааг утга, яг зөв буцах утга болон буруу оролтыг шалгах 3 нэмэлт тест бичсэн.

Үр дүнд нь:

- JUnit-ийн 9 тест бүгд амжилттай болсон.
- Branch Coverage 100% хүрсэн.
- PIT-ийн 63 мутант бүгд KILLED болсон.
- Mutation Score 100% хүрсэн.

**Дүгнэлт:** Code Coverage өндөр байх нь тестийн чанар хангалттай гэсэн үг биш. Mutation Testing нь тестүүд бодит алдааг илрүүлж чадах эсэхийг үнэлэхэд ашигтай.
