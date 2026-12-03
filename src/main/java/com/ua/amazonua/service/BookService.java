package com.ua.amazonua.service;

import com.ua.amazonua.web.dto.BookCardDto;
import com.ua.amazonua.web.dto.BookDetailDto;
import com.ua.amazonua.web.dto.BookRequest;

import java.util.List;

/**
 * Контракт сервісу товарів (бізнес-логіка).
 *
 * ШАР: service (абстракція). Контролер залежить від цього інтерфейсу, а не
 * від реалізації — DIP. Це ж полегшує тести (можна підставити мок/стаб).
 *
 * Заняття 1/2: до читання (findAll/findById з 1/1) додано повний CRUD —
 * створення, оновлення, видалення — та фільтр за категорією.
 */
public interface BookService {

    /** Список товарів для карток; якщо genre != null — лише цієї категорії. */
    List<BookCardDto> findAll(String genre);

    /** Один товар з повними деталями; кидає BookNotFoundException, якщо нема. */
    BookDetailDto findById(Long id);

    /** Створити товар; повертає створений із призначеним id. */
    BookDetailDto create(BookRequest request);

    /** Оновити товар за id; кидає BookNotFoundException, якщо нема. */
    BookDetailDto update(Long id, BookRequest request);

    /** Видалити товар за id; кидає BookNotFoundException, якщо нема. */
    void delete(Long id);
}
