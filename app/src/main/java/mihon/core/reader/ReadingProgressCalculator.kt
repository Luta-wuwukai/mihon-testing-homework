package mihon.core.reader

/**
 * Calculates page-based reading progress for the reader screen.
 */
class ReadingProgressCalculator {

    fun normalizeCurrentPage(currentPage: Int, totalPages: Int): Int {
        if (totalPages <= 0) return 0
        return currentPage.coerceIn(1, totalPages)
    }

    fun progressPercent(currentPage: Int, totalPages: Int): Int {
        if (totalPages <= 0) return 0

        val normalizedPage = normalizeCurrentPage(currentPage, totalPages)
        return ((normalizedPage.toDouble() / totalPages) * 100).toInt()
    }

    fun remainingPages(currentPage: Int, totalPages: Int): Int {
        if (totalPages <= 0) return 0

        val normalizedPage = normalizeCurrentPage(currentPage, totalPages)
        return totalPages - normalizedPage
    }

    fun isCompleted(currentPage: Int, totalPages: Int): Boolean {
        if (totalPages <= 0) return false
        return normalizeCurrentPage(currentPage, totalPages) == totalPages
    }
}
