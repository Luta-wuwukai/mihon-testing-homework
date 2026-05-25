package mihon.core.reader

import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class ReadingProgressRecorderMockKTest {

    private lateinit var repository: ReadingProgressRepository
    private lateinit var recorder: ReadingProgressRecorder

    @BeforeEach
    fun setUp() {
        repository = mockk(relaxed = true)
        recorder = ReadingProgressRecorder(
            calculator = ReadingProgressCalculator(),
            repository = repository,
        )
    }

    @Test
    fun `records normalized progress in repository`() {
        val completed = recorder.record(mangaId = 42L, currentPage = 5, totalPages = 10)

        assertFalse(completed)
        verify {
            repository.saveProgress(
                mangaId = 42L,
                currentPage = 5,
                totalPages = 10,
                completed = false,
            )
        }
    }

    @Test
    fun `records completed progress when current page reaches the end`() {
        val completed = recorder.record(mangaId = 42L, currentPage = 99, totalPages = 10)

        assertTrue(completed)
        verify {
            repository.saveProgress(
                mangaId = 42L,
                currentPage = 10,
                totalPages = 10,
                completed = true,
            )
        }
    }

    @Test
    fun `does not record progress for empty chapter`() {
        val completed = recorder.record(mangaId = 42L, currentPage = 1, totalPages = 0)

        assertFalse(completed)
        verify(exactly = 0) {
            repository.saveProgress(any(), any(), any(), any())
        }
    }
}
