package bookstore.example.crud.service;

import bookstore.example.crud.dto.BookDto;
import bookstore.example.crud.model.Book;
import bookstore.example.crud.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> allBooks(){
        return bookRepository.findAll();

    }

    public List<Book> bookByAuthor(String author)
    {
        return bookRepository.findByAuthor(author);
    }

    public Book bookByIsbn(String isbn)
    {
        return bookRepository.findByIsbn(isbn);
    }
   public Book addBook(BookDto bookDto)
    {
        Book book = new Book();
        book.setName(bookDto.getName());
        book.setAuthor(bookDto.getAuthor());
        book.setGenre(bookDto.getGenre());
        book.setStock(bookDto.getStock());
        book.setPrice(bookDto.getPrice());
        book.setIsbn(bookDto.getIsbn());

        bookRepository.save(book);

        return book;
    }

   public Book updateBook(BookDto bookDto, String isbn)
    {
        Book book = bookByIsbn(isbn);
        book.setName(bookDto.getName());
        book.setAuthor(bookDto.getAuthor());
        book.setGenre(bookDto.getGenre());
        book.setStock(bookDto.getStock());
        book.setPrice(bookDto.getPrice());
        book.setIsbn(bookDto.getIsbn());
        bookRepository.save(book);

        return book;
    }

    public Book deleteBook(String isbn)
    {
        Book book = bookByIsbn(isbn);

        bookRepository.delete(book);
        return book;
    }
}
