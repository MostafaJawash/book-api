package com.example.bookapi.service;

import com.example.bookapi.exception.BadRequestException;
import com.example.bookapi.exception.NotFoundException;
import com.example.bookapi.model.Book;
import com.example.bookapi.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    // حقن الاعتمادية عبر الـ constructor (والاعتماد على الـ Interface)
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book addBook(Book book) {
        if (book == null) {
            throw new BadRequestException("Request body is required");
        }
        if (isBlank(book.getTitle())) {
            throw new BadRequestException("Title must not be empty");
        }
        if (isBlank(book.getAuthor())) {
            throw new BadRequestException("Author must not be empty");
        }
        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.deleteById(id)) {
            throw new NotFoundException("Book with id " + id + " not found");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
