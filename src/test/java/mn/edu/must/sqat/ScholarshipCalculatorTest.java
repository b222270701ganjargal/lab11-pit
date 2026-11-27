package mn.edu.must.sqat;

// ЛАБ 11-ийн ЭХЛЭЛИЙН тестийн багц.
// АНХААР: Энэ багц JaCoCo-гоор Line 100% (Branch 38/41) өгдөг —
// гэхдээ assertion-ууд нь ЗОРИУДААР СУЛ бичигдсэн.
// Таны даалгавар: PIT-ээр амьд үлдсэн мутантуудыг олж,
// тестүүдийг ХҮЧТЭЙ болгож mutation score-ийг өсгөх.

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() { calc = new ScholarshipCalculator(); }

    // ---- letterGrade: бүх салааг дайрдаг, гэхдээ юу ч нарийн шалгадаггүй ----

    @Test
    void letterGrade_returnsSomethingForAllRanges() {
        assertNotNull(calc.letterGrade(95));
        assertNotNull(calc.letterGrade(85));
        assertNotNull(calc.letterGrade(75));
        assertNotNull(calc.letterGrade(65));
        assertNotNull(calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    // ---- gpa: давталт, switch-ийн бүх салаа — гэхдээ зөвхөн муж шалгана ----

    @Test
    void gpa_isAlwaysInRange() {
        double g1 = calc.gpa(new double[]{95, 85});
        double g2 = calc.gpa(new double[]{75, 65});
        double g3 = calc.gpa(new double[]{40});
        assertTrue(g1 >= 0 && g1 <= 4);
        assertTrue(g2 >= 0 && g2 <= 4);
        assertTrue(g3 >= 0 && g3 <= 4);
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    // ---- scholarship: бүх дүрмийн салаа — гэхдээ зөвхөн муж шалгана ----

    @Test
    void scholarship_isAlwaysValidPercent() {
        int s1 = calc.scholarship(3.9, 16, false);
        int s2 = calc.scholarship(3.5, 13, false);
        int s3 = calc.scholarship(3.1, 5, false);
        int s4 = calc.scholarship(2.0, 1, false);
        int s5 = calc.scholarship(4.0, 20, true);
        assertTrue(s1 >= 0 && s1 <= 100);
        assertTrue(s2 >= 0 && s2 <= 100);
        assertTrue(s3 >= 0 && s3 <= 100);
        assertTrue(s4 >= 0 && s4 <= 100);
        assertTrue(s5 >= 0 && s5 <= 100);
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }

@Test
void letterGrade_exactBoundaryValues() {
    assertAll(
        () -> assertEquals("F", calc.letterGrade(0)),
        () -> assertEquals("F", calc.letterGrade(59.99)),
        () -> assertEquals("D", calc.letterGrade(60)),
        () -> assertEquals("D", calc.letterGrade(69.99)),
        () -> assertEquals("C", calc.letterGrade(70)),
        () -> assertEquals("C", calc.letterGrade(79.99)),
        () -> assertEquals("B", calc.letterGrade(80)),
        () -> assertEquals("B", calc.letterGrade(89.99)),
        () -> assertEquals("A", calc.letterGrade(90)),
        () -> assertEquals("A", calc.letterGrade(100))
    );
}

@Test
void gpa_exactGradePoints() {
    assertAll(
        () -> assertEquals(4.0, calc.gpa(new double[]{95}), 0.001),
        () -> assertEquals(3.0, calc.gpa(new double[]{85}), 0.001),
        () -> assertEquals(2.0, calc.gpa(new double[]{75}), 0.001),
        () -> assertEquals(1.0, calc.gpa(new double[]{65}), 0.001),
        () -> assertEquals(0.0, calc.gpa(new double[]{50}), 0.001),
        () -> assertEquals(2.0,
            calc.gpa(new double[]{95, 85, 75, 65, 50}), 0.001)
    );
}

@Test
void scholarship_exactBoundaryValues() {
    assertAll(
        // 100 онооны тэтгэлэг
        () -> assertEquals(100, calc.scholarship(3.8, 15, false)),
        () -> assertEquals(100, calc.scholarship(4.0, 15, false)),

        // 70 онооны тэтгэлэг
        () -> assertEquals(70, calc.scholarship(3.79, 15, false)),
        () -> assertEquals(70, calc.scholarship(3.8, 14, false)),
        () -> assertEquals(70, calc.scholarship(3.4, 12, false)),

        // 50 онооны тэтгэлэг
        () -> assertEquals(50, calc.scholarship(3.39, 12, false)),
        () -> assertEquals(50, calc.scholarship(3.4, 11, false)),
        () -> assertEquals(50, calc.scholarship(3.0, 10, false)),
        () -> assertEquals(50, calc.scholarship(3.0, 0, false)),

        // Тэтгэлэг олгохгүй
        () -> assertEquals(0, calc.scholarship(2.99, 15, false)),
        () -> assertEquals(0, calc.scholarship(0.0, 0, false)),
        () -> assertEquals(0, calc.scholarship(3.9, 16, true)),

        // Буруу оролт
        () -> assertThrows(IllegalArgumentException.class,
            () -> calc.scholarship(-0.1, 15, false)),
        () -> assertThrows(IllegalArgumentException.class,
            () -> calc.scholarship(4.1, 15, false)),
        () -> assertThrows(IllegalArgumentException.class,
            () -> calc.scholarship(3.5, -1, false))
    );
}

}
