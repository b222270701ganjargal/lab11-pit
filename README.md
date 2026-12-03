
# Лаборатори №11 — PIT Mutation Testing

**Хичээл:** Программ хангамжийн чанарын баталгаа, туршилт  
**Сэдэв:** Mutation Testing — JUnit 5, JaCoCo, PIT  
**Оюутны нэр, код:** Г.Ганжаргал , B222270701


## Орчны хувилбарын шалгалт

### java -version

```text
openjdk version "17.0.8.1" 2023-08-24
OpenJDK Runtime Environment Temurin-17.0.8.1+1 (build 17.0.8.1+1)
OpenJDK 64-Bit Server VM Temurin-17.0.8.1+1 (build 17.0.8.1+1, mixed mode, sharing)
```

### mvn -version

```text
Apache Maven 3.10.0
Maven home: C:\tools\apache-maven-3.10.0-bin\apache-maven-3.10.0
Java version: 17.0.8.1, vendor: Eclipse Adoptium
OS name: "windows 11", arch: "amd64"
```
  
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

### 5.4. A хэсэг — SURVIVED мутантуудын ангилал

PIT-ийн анхны тайланд 63 мутантаас 17 нь KILLED, 46 нь SURVIVED болсон.

Доорх хүснэгтэд 46 мутантыг эх кодын мөр болон PIT-ийн мутацийн дугаараар нь бүлэглэн ангилав.

| Кодын мөр | PIT дугаар | Тоо | Мутацийн төрөл | Ангилал |
|---|---|---:|---|---|
| 20 | 3, 4 | 2 | Changed conditional boundary | Тест дутуу |
| 23 | 1–4 | 4 | Return value, conditional boundary, removed conditional | Тест дутуу |
| 24 | 1–4 | 4 | Removed conditional, conditional boundary, return value | Тест дутуу |
| 25 | 1–4 | 4 | Removed conditional, return value, conditional boundary | Тест дутуу |
| 26 | 1–4 | 4 | Removed conditional, return value, conditional boundary | Тест дутуу |
| 27 | 1 | 1 | Replaced return value with empty string | Тест дутуу |
| 36 | 1 | 1 | Changed switch default to first case | Тест дутуу |
| 38 | 1 | 1 | Replaced addition with subtraction | Тест дутуу |
| 40 | 1 | 1 | Replaced addition with subtraction | Тест дутуу |
| 44 | 1 | 1 | Replaced double return with 0.0 | Тест дутуу |
| 48 | 1, 4, 6 | 3 | Changed conditional boundary, removed conditional | Тест дутуу |
| 51 | 1, 2 | 2 | Removed conditional (hasViolation) | Тест дутуу |
| 52 | 1–7 | 7 | Return value, removed conditional, conditional boundary | Тест дутуу |
| 53 | 1–7 | 7 | Return value, removed conditional, conditional boundary | Тест дутуу |
| 54 | 1–4 | 4 | Return value, removed conditional, conditional boundary | Тест дутуу |
| **Нийт** | | **46** | | **46 тест дутуу** |

#### Мутантууд амьд үлдсэн шалтгаан

**1. letterGrade() — 19 мутант**

Анхны тестүүд онооны ангилал бүрээр зөв утга буцаж байгааг хангалттай шалгаагүй. Иймээс нөхцөлийн заагийг өөрчилсөн болон буцах утгыг хоосон мөр болгосон мутантууд амьд үлдсэн.

Сайжруулалт: `letterGrade_exactBoundaryValues()` тестээр онооны заагууд болон A, B, C, D, F үнэлгээг `assertEquals()` ашиглан шалгасан.

**2. gpa() — 4 мутант**

Анхны тестүүд үнэлгээ бүрийн зөв оноо, арифметик үйлдэл болон буцах голч дүнг нарийн баталгаажуулаагүй.

Сайжруулалт: `gpa_exactGradePoints()` тестээр онооны нийлбэр, дундаж болон үнэлгээ тус бүрийн зөв утгыг шалгасан.

**3. scholarship() — 23 мутант**

Анхны тестүүд GPA, кредитийн зааг, сахилгын зөрчил болон тэтгэлгийн 100, 70, 50, 0 гэсэн буцах утгуудыг хангалттай шалгаагүй.

Сайжруулалт: `scholarship_exactBoundaryValues()` тестээр нөхцөл бүрийн яг зөв үр дүн болон буруу оролтыг шалгасан.

#### Equivalent мутантын тухай

Анхны тайланд амьд үлдсэн 46 мутант бүгд сайжруулсан тестүүдийн дараа KILLED болсон.

Иймээс эдгээрийг Equivalent гэж ангилах үндэслэлгүй. Анх амьд үлдсэн шалтгаан нь тестийн шалгалтын сул тал байсан.

**Эцсийн үр дүн:**

- Baseline: KILLED 17, SURVIVED 46 — 27%
- Improved: KILLED 63, SURVIVED 0 — 100%

Энэ нь Line Coverage 100% байсан ч тестийн чанар хангалтгүй байж болдгийг харуулсан.

## 6. Сайжруулсан JUnit тестүүд

`ScholarshipCalculatorTest.java` файлд 4 шинэ тест нэмсэн.

### 6.1. letterGrade_exactBoundaryValues()

`assertEquals()` ашиглан 0, 59.99, 60, 69.99, 70, 79.99, 80, 89.99, 90, 100 утгуудын зөв үнэлгээг шалгасан.

### 6.2. gpa_exactGradePoints()

A, B, C, D, F үнэлгээний GPA оноо болон олон үнэлгээний дундажийг шалгасан.

### 6.3. scholarship_exactBoundaryValues()

100, 70, 50, 0 онооны тэтгэлгийн нөхцөл, GPA ба кредитийн заагууд, сахилгын зөрчил, буруу оролтуудыг шалгасан.

Тестүүдэд `assertEquals()`, `assertThrows()`, `assertAll()` ашигласан.

### 6.4. scholarship_zeroGpaIsValid()

GPA = 0.0 нь зөвшөөрөгдсөн зааг утга болохыг
шалгасан. Ингэснээр 48-р мөрийн сүүлийн
SURVIVED мутантыг KILLED болгож,
Mutation Score 100% хүрсэн.

## 7. Сайжруулсан туршилтын үр дүн

Maven:

- Tests run: 10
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


| Үзүүлэлт | Baseline | B1 | B2 (Final) |
|---|---:|---:|---:|
| JUnit тестийн тоо | 6 | 6 | 10 |
| Line Coverage | 100% | 100% | 100% |
| Branch Coverage | 92.7% | 92.7% | 100% |
| PIT нийт мутант | 63 | 63 | 63 |
| KILLED | 17 | 45 | 63 |
| SURVIVED | 46 | 18 | 0 |
| Mutation Score | 27% | 71% | 100% |

### Хэмжилтийн нотолгоо

- Baseline: `results/pit-baseline.txt` — 17/63 (27%)
- B1: `results/pit-B1.txt` — 45/63 (71%)
- B2 эхний хэмжилт: `results/pit-B2-initial.txt` — 62/63 (98%)
- B2 эцсийн хэмжилт: `results/pit-B2.txt` — 63/63 (100%)

B1 үе шатанд assertion-уудыг сайжруулснаар mutation score 27%-аас 71% болсон. B2 үед зааг утгын тестүүд нэмэгдэж, эцсийн байдлаар бүх 63 мутантыг илрүүлсэн.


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

Үүний дараа зааг утга, яг зөв буцах утга болон буруу оролтыг шалгах 4 нэмэлт тест бичсэн.

Үр дүнд нь:

- JUnit-ийн 10 тест бүгд амжилттай болсон.
- Branch Coverage 100% хүрсэн.
- PIT-ийн 63 мутант бүгд KILLED болсон.
- Mutation Score 100% хүрсэн.

**Дүгнэлт:** Code Coverage өндөр байх нь тестийн чанар хангалттай гэсэн үг биш. Mutation Testing нь тестүүд бодит алдааг илрүүлж чадах эсэхийг үнэлэхэд ашигтай.

### AI-аар бичүүлсэн тестийг Mutation Score-оор шалгахын ач холбогдол

AI-аар бичүүлсэн JUnit тестүүд амжилттай ажиллаж,
Code Coverage 100% хүрсэн ч бодит алдааг бүрэн
илрүүлнэ гэсэн баталгаа биш.

Эхний 6 тестээр Line Coverage 100% байсан ч
63 мутантаас зөвхөн 17-г илрүүлж, Mutation Score 27% гарсан.

Assertion болон зааг утгын тестүүдийг сайжруулсны дараа
63 мутантыг бүгдийг нь илрүүлж, Mutation Score 100% болсон.

Иймээс AI-аар үүсгэсэн тестүүдийн чанарыг зөвхөн
Code Coverage-оор бус, PIT Mutation Testing-ээр
давхар үнэлэх шаардлагатай.

## Хэсэг C — Manual Mutation Testing

### C1. Гараар мутант үүсгэж шалгасан нь

`ScholarshipCalculator.java` файлын 52-р мөр дэх `gpa >= 3.8` нөхцөлийг түр хугацаанд `gpa > 3.8` болгон өөрчилсөн. Энэ нь 3.8 гэсэн зааг утгыг хассан *conditional boundary mutation* юм.

`mvn clean test` ажиллуулахад `scholarship_exactBoundaryValues()` тест унасан.

- Tests run: 10, Failures: 1, Errors: 0, Skipped: 0
- Expected: 100, Actual: 70
- Maven: `BUILD FAILURE`
- Нотолгоо: `results/mvn-test-manual-mutant.txt`

Тест дууссаны дараа `gpa >= 3.8` нөхцөлийг анхны хэлбэрт сэргээсэн. `git diff`-ээр эх код өөрчлөгдөөгүйг, `mvn clean verify` командаар 10 тест амжилттай болж `BUILD SUCCESS` гарсныг шалгасан.

### C2. Equivalent mutant-ийн тайлбар

Equivalent mutant гэдэг нь эх кодоос бичиглэлээрээ ялгаатай боловч боломжит бүх оролтод ижил үр дүн гаргадаг өөрчлөлт юм. Ийм мутантыг тестээр устгах боломжгүй тул бодит алдаатай мутантаас ялгаж, яагаад эквивалент болохыг тайлбарлах шаардлагатай.
  Жишээ нь, `if (gpa >= 3.8 && credits >= 15)` нөхцөлийг
`if (credits >= 15 && gpa >= 3.8)` гэж өөрчилбөл
equivalent mutant үүснэ.

Учир нь хоёр нөхцөлийн дараалал солигдсон боловч
логик үр дүн өөрчлөгдөхгүй тул ямар ч JUnit тест
энэ мутантыг KILLED болгож чадахгүй.