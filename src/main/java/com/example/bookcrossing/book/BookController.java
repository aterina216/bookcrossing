package com.example.bookcrossing.book;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) String city){
        if (city != null) {
            return bookRepository.findAllByCity(city);
        }
        return bookRepository.findAll();
    }

    @PostMapping
    public Book addBook(@Valid @RequestBody Book book){
        return bookRepository.save(book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id){
        bookRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @Valid @RequestBody Book updated){
        return bookRepository.findById(id)
                .map(book -> {
                    book.setTitle(updated.getTitle());
                    book.setAuthor(updated.getAuthor());
                    book.setCity(updated.getCity());
                    book.setPrice(updated.getPrice());
                    book.setCondition(updated.getCondition());
                    book.setDescription(updated.getDescription());
                    book.setPhotoUrl(updated.getPhotoUrl());
                    book.setStatus(updated.getStatus());
                    return bookRepository.save(book);
                })
                .orElseThrow(() -> new RuntimeException("Book not found: " + id));
    }
}
