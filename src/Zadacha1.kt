

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val library = Library()
    println(library.originalBooksList)

    val exampleBook = Book (title = "йПреступление и наказание", price = 200, author = "Федор Достоевский" )
    library.addBook(exampleBook)

    val findTitle = "Преступление и наказание"
    val findAuthor = "Федор Достоевский"

    try {
        val book = library.chooseBook(maxPrice=300, title = findTitle, authorName = findAuthor )
        println("Успех! Найдена книга: $book")
    } catch (e: BookNotFoundException) {
        System.err.println("Тест провален. ${e.message}")
    }

    library.sortedBooks.forEach {
        println("Отсортированный список: ${it.title}, ${it.author}, ${it.price}")
    }

    println("Конец программы")
}







