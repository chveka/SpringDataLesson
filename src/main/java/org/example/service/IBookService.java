package org.example.service;

import org.example.entity.Book;

import java.util.List;
import java.util.Optional;

public interface IBookService {

    Book createBook(Book book);

    List<Book> getAllBooks();

    Optional<Book> getBookById(Long id);

    List<Book> getBooksByAuthor(String author);

    Book updateBook(Long id, Book book);

    boolean deleteBook(Long id);
}