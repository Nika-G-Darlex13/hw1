

data class Book(
    val title: String,
    val price: Int,
    val author: String,
) : Comparable<Book> {
    override fun compareTo(other: Book): Int {
        val titleComparison = this.title.compareTo(other.title)
        if (titleComparison != 0) {
            return titleComparison
        }

        val authorComparison = this.author.compareTo(other.author)
        if (authorComparison != 0) {
            return authorComparison
        }

        val priceComparison = this.price.compareTo(other.price)
        return -priceComparison
    }
}
