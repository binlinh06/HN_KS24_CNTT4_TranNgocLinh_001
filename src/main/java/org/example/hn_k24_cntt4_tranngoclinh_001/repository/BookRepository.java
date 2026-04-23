package org.example.hn_k24_cntt4_tranngoclinh_001.repository;


import org.example.hn_k24_cntt4_tranngoclinh_001.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {
    private List<Book> books = new ArrayList<>();

    public BookRepository() {
        books.add(new Book(1L, "Đắc Nhân Tâm", "Dũng", 10, "book1.jpg"));
        books.add(new Book(2L, "Truyện Kiều", "Du", 9, "book2.jpg"));
        books.add(new Book(3L, "Liêu Trai Tri Dị", "Dung", 8, "book3.jpg"));
    }

    public List<Book> findAll() {
        return books;
    }

    public void save(Book b) {
        Book existing = findById(b.getId());

        if (existing != null) {
            update(b);
        } else {
            books.add(b);
        }
    }

    public Book findById(Long id) {
        return books.stream()
                .filter(g -> g.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void delete(Long id) {
        books.removeIf(b -> b.getId().equals(id));
    }

    public void update(Book book) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(book.getId())) {
                books.set(i, book);
                break;
            }
        }
    }
}