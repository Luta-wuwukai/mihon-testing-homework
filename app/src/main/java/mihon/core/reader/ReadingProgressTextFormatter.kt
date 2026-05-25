package mihon.core.reader

import android.text.TextUtils

class ReadingProgressTextFormatter(
    private val calculator: ReadingProgressCalculator = ReadingProgressCalculator(),
) {

    fun hasReadableTitle(title: String?): Boolean {
        return !TextUtils.isEmpty(title?.trim())
    }

    fun format(currentPage: Int, totalPages: Int): String {
        if (totalPages <= 0) {
            return "No pages available"
        }

        val normalizedPage = calculator.normalizeCurrentPage(currentPage, totalPages)
        val percent = calculator.progressPercent(normalizedPage, totalPages)
        return "Page $normalizedPage of $totalPages ($percent%)"
    }
}
