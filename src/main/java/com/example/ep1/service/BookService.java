package com.example.ep1.service;

import com.example.ep1.model.Book;

import java.util.List;

public interface BookService {

    List<Book> getAll();

    Book getById(Long id);

    Book create(Book book);

    Book update(Long id, Book book);

    void delete(Long id);
}