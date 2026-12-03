package com.ua.amazonua.repository;

import com.ua.amazonua.domain.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory реалізація {@link BookRepository} (заняття 1/2 — ще без БД).
 *
 * ШАР: repository (реалізація). Відповідає ЛИШЕ за зберігання/пошук
 * (SRP) — наповнення стартовими даними винесено в окремий BookSeeder.
 *
 * Сховище — {@link ConcurrentHashMap}; id видає {@link AtomicLong}.
 * На кроці 2 цей клас замінить JPA-реалізація за тим самим інтерфейсом.
 */
@Repository
public class InMemoryBookRepository implements BookRepository {

    private final Map<Long, Book> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public List<Book> findByGenre(String genre) {
        return storage.values().stream()
                .filter(p -> genre.equalsIgnoreCase(p.getGenre()))
                .toList();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Book save(Book book) {
        if (book.getId() == null) {
            book.setId(sequence.incrementAndGet());
        }
        storage.put(book.getId(), book);
        return book;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }

    @Override
    public void deleteAll() {
        storage.clear();
        sequence.set(0); // скидаємо лічильник, щоб id після повторного seed були передбачувані (1, 2, ...)
    }
}
