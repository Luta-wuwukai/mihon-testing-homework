package mihon.core.reader

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.ConscryptMode

@RunWith(RobolectricTestRunner::class)
@ConscryptMode(ConscryptMode.Mode.OFF)
@Config(
    application = Application::class,
    manifest = Config.NONE,
    sdk = [28],
)
class ReadingProgressTextFormatterRobolectricTest {

    private lateinit var formatter: ReadingProgressTextFormatter

    @Before
    fun setUp() {
        formatter = ReadingProgressTextFormatter()
    }

    @Test
    fun formatsReadingProgress() {
        assertEquals("Page 5 of 10 (50%)", formatter.format(currentPage = 5, totalPages = 10))
    }

    @Test
    fun clampsPageBeforeFormattingProgress() {
        assertEquals("Page 10 of 10 (100%)", formatter.format(currentPage = 99, totalPages = 10))
    }

    @Test
    fun formatsEmptyChapterMessage() {
        assertEquals("No pages available", formatter.format(currentPage = 1, totalPages = 0))
    }

    @Test
    fun detectsReadableTitleUsingAndroidTextUtils() {
        assertTrue(formatter.hasReadableTitle("Chapter 1"))
        assertFalse(formatter.hasReadableTitle("   "))
        assertFalse(formatter.hasReadableTitle(null))
    }
}
