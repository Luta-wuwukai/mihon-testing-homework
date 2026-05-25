package mihon.core.reader

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class ReadingProgressCalculatorTest {

    private lateinit var calculator: ReadingProgressCalculator

    @BeforeEach
    fun setUp() {
        calculator = ReadingProgressCalculator()
    }

    @Test
    fun `normalizes current page within valid page range`() {
        assertEquals(1, calculator.normalizeCurrentPage(0, 10))
        assertEquals(5, calculator.normalizeCurrentPage(5, 10))
        assertEquals(10, calculator.normalizeCurrentPage(12, 10))
    }

    @Test
    fun `returns zero page when total pages are not positive`() {
        assertEquals(0, calculator.normalizeCurrentPage(3, 0))
        assertEquals(0, calculator.normalizeCurrentPage(3, -1))
    }

    @Test
    fun `calculates reading progress percent`() {
        assertEquals(10, calculator.progressPercent(1, 10))
        assertEquals(50, calculator.progressPercent(5, 10))
        assertEquals(100, calculator.progressPercent(10, 10))
    }

    @Test
    fun `clamps progress percent for invalid current pages`() {
        assertEquals(10, calculator.progressPercent(-5, 10))
        assertEquals(100, calculator.progressPercent(99, 10))
    }

    @Test
    fun `returns zero progress when total pages are not positive`() {
        assertEquals(0, calculator.progressPercent(1, 0))
        assertEquals(0, calculator.progressPercent(1, -3))
    }

    @Test
    fun `calculates remaining pages`() {
        assertEquals(9, calculator.remainingPages(1, 10))
        assertEquals(5, calculator.remainingPages(5, 10))
        assertEquals(0, calculator.remainingPages(10, 10))
    }

    @Test
    fun `detects completed reading progress`() {
        assertFalse(calculator.isCompleted(1, 10))
        assertTrue(calculator.isCompleted(10, 10))
        assertTrue(calculator.isCompleted(20, 10))
    }

    @Test
    fun `does not mark empty chapter as completed`() {
        assertFalse(calculator.isCompleted(0, 0))
        assertFalse(calculator.isCompleted(1, -1))
    }
}
