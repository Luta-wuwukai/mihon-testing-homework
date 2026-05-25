package mihon.core.reader

class ReadingProgressRecorder(
    private val calculator: ReadingProgressCalculator,
    private val repository: ReadingProgressRepository,
) {

    fun record(mangaId: Long, currentPage: Int, totalPages: Int): Boolean {
        if (totalPages <= 0) return false

        val normalizedPage = calculator.normalizeCurrentPage(currentPage, totalPages)
        val completed = calculator.isCompleted(normalizedPage, totalPages)
        repository.saveProgress(
            mangaId = mangaId,
            currentPage = normalizedPage,
            totalPages = totalPages,
            completed = completed,
        )
        return completed
    }
}
