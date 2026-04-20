package org.example.hn_k24_cntt4_tranngoclinh_001.controller;

import jakarta.validation.Valid;
import org.example.hn_k24_cntt4_tranngoclinh_001.model.Book;
import org.example.hn_k24_cntt4_tranngoclinh_001.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
public class BookController {
    @Autowired
    private BookService service;
    @GetMapping("/")
    public String list(
            @RequestParam(value = "keyword", required = false) String keyword,
            Model model
    ) {
        List<Book> books;

        if (keyword != null && !keyword.trim().isEmpty()) {
            books = service.search(keyword.trim());
            model.addAttribute("keyword", keyword);
        } else {
            books = service.findAll();
        }

        model.addAttribute("books", books);
        return "book-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "book-form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("book") Book book,
            BindingResult result,
            @RequestParam("file") MultipartFile file,
            Model model
    ) throws IOException {
        if (result.hasErrors()) {
            return "book-form";
        }

        if (!file.isEmpty()) {
            String uploadDir = "F:\\IT\\HN_K24_CNTT4_TranNgocLinh_001\\src\\main\\webapp\\images\\";
            File dir = new File(uploadDir);

            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            file.transferTo(new File(uploadDir + fileName));

            book.setCoverImage(fileName);
        } else {
            if (book.getId() != null) {
                Book old = service.findById(book.getId());
                if (old != null) {
                    book.setCoverImage(old.getCoverImage());
                }
            }
        }

        service.save(book);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Book book = service.findById(id);

        if (book == null) {
            return "redirect:/";
        }

        model.addAttribute("book", book);
        return "book-form";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
