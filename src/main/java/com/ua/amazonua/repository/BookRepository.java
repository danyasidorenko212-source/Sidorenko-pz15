package com.ua.amazonua.repository;

import com.ua.amazonua.domain.Book;

import java.util.List;
import java.util.Optional;

/**
 * Контракт сховища товарів (ПОРТ).
 *
 * ШАР: repository (абстракція). Сервіс залежить САМЕ від цього інтерфейсу,
 * а не від конкретної реалізації — це DIP (Dependency Inversion).
 *
 * Заняття 1/2: реалізація — {@link InMemoryBookRepository}; додано методи
 * видалення та пошуку за категорією (для повного CRUD і фільтра).
 * Крок 2: з'явиться JPA-реалізація; сервіс і контролер не зміняться.
 */
public interface BookRepository {

    List<Book> findAll();

    List<Book> findByGenre(String genre);

    Optional<Book> findById(Long id);

    Book save(Book book);

    boolean deleteById(Long id);

    /**
     * Видалити ВСІ записи зі сховища.
     * Потрібно для ізоляції інтеграційних тестів: кожен тест має стартувати з
     * відомого стану, щоб тести не впливали один на одного. У Модулі 2 (реальна БД)
     * цей метод надасть {@code JpaRepository.deleteAll()}.
     */
    void deleteAll();
}
