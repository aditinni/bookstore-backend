package bookstore.example.crud.controller;

import bookstore.example.crud.dto.BookDto;
import bookstore.example.crud.model.Book;
import bookstore.example.crud.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookstore")
@CrossOrigin("http://localhost:5173")
public class BookController {

    @Autowired
    private BookService bookService;

    // Fetch all books in the store's inventory [cite: 194, 210]
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookService.allBooks();
    }

    // Create: Saving a brand new book to MongoDB Atlas [cite: 193, 209]
    @PostMapping("/add-books")
    public Book addBooks(@RequestBody BookDto bookDto) {
        return bookService.addBook(bookDto);
    }

    // Read: Find books by author name using a Query Parameter [cite: 73, 76, 81]
    // Postman URL: http://localhost:8080/api/bookstore/author?author=Ruskin Bond
    @GetMapping("/author/{author}")
    public List<Book> booksByAuthor(@PathVariable String author) {
        return bookService.bookByAuthor(author);
    }

    // Read: Find a specific book by its ISBN using a Query Parameter [cite: 82, 194]
    // Postman URL: http://localhost:8080/api/bookstore/isbn?isbn=83729...
    @GetMapping("/isbn/{isbn}")
    public Book booksByIsbn(@PathVariable String isbn) {
        return bookService.bookByIsbn(isbn);
    }


    @PutMapping("/update-book/{isbn}")
    public Book updateBooks(@RequestBody BookDto bookDto, @PathVariable String isbn) {
        return bookService.updateBook(bookDto, isbn);
    }

    // Delete: Removing a book from the database entirely [cite: 196, 213]
    // Postman URL: http://localhost:8080/api/bookstore/delete-book/83729...
    @DeleteMapping("/delete-book/{isbn}")
    public Book deleteBooks(@PathVariable String isbn) {
      return  bookService.deleteBook(isbn);
    }
}