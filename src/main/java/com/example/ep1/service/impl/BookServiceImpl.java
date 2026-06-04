package com.example.ep1.service.impl;

import com.example.ep1.exception.ResourceNotFoundException;
import com.example.ep1.model.Book;
import com.example.ep1.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final List<Book> books = new ArrayList<>();

    private Long currentId = 1L;

    @Override
    public List<Book> getAll() {
        return books;
    }

    @Override
    public Book getById(Long id) {

        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));
    }

    @Override
    public Book create(Book book) {

        book.setId(currentId++);

        books.add(book);

        return book;
    }

    @Override
    public Book update(Long id, Book book) {

        Book existing = getById(id);

        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setPrice(book.getPrice());

        return existing;
    }

    @Override
    public void delete(Long id) {

        Book existing = getById(id);

        books.remove(existing);
    }
}