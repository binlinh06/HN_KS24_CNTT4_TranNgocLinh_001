package org.example.hn_k24_cntt4_tranngoclinh_001.service;

import org.example.hn_k24_cntt4_tranngoclinh_001.model.Book;
import org.example.hn_k24_cntt4_tranngoclinh_001.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public List<Book> findAll() {
        return repo.findAll();
    }

    public void save(Book b) {
        repo.save(b);
    }

    public Book findById(Long id) {
        return repo.findById(id);
    }

    public void delete(Long id) {
        repo.delete(id);
    }
    public List<Book> search(String keyword) {
        return repo.findAll().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(keyword.toLowerCase())
                        || b.getAuthor().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}

