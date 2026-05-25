package mihon.core.reader

interface ReadingProgressRepository {
    fun saveProgress(mangaId: Long, currentPage: Int, totalPages: Int, completed: Boolean)
}
