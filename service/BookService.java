package com.example.bai1.service;

import com.example.bai1.exception.BookNotFoundException;
import com.example.bai1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public BookService() {
        books.add(Book.builder()
                .id(sequence.getAndIncrement())
                .title("Clean Code")
                .author("Robert C. Martin")
                .price(150000.0)
                .build());

        books.add(Book.builder()
                .id(sequence.getAndIncrement())
                .title("Spring Boot in Action")
                .author("Craig Walls")
                .price(180000.0)
                .build());
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book createBook(Book request) {
        validateBook(request);

        Book book = Book.builder()
                .id(sequence.getAndIncrement())
                .title(request.getTitle())
                .author(request.getAuthor())
                .price(request.getPrice())
                .build();

        books.add(book);
        return book;
    }

    public Book updateBook(Long id, Book request) {
        validateBook(request);

        Book book = getBookById(id);
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());
        return book;
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        books.remove(book);
    }

    private void validateBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }

        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new IllegalArgumentException("Author must not be blank");
        }

        if (book.getPrice() == null || book.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
    }
}
