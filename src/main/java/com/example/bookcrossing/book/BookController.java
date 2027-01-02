package com.example.bookcrossing.book;

import com.example.bookcrossing.book.dto.BookCreateRequest;
import com.example.bookcrossing.book.dto.BookResponse;
import com.example.bookcrossing.book.dto.BookUpdateRequest;
import com.example.bookcrossing.user.User;
import com.example.bookcrossing.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public BookController(BookRepository bookRepository, UserRepository userRepository){
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<BookResponse> getBooks(@RequestParam(required = false) String city){
        List<Book> books = city != null
                ? bookRepository.findAllByCity(city)
                : bookRepository.findAll();
        return books.stream().map(BookResponse::from).toList();
    }

    @PostMapping
    public BookResponse addBook(@Valid @RequestBody BookCreateRequest req){
        String email = (String) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        User owner = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = new Book();
        book.setTitle(req.title());
        book.setAuthor(req.author());
        book.setCity(req.city());
        book.setPrice(req.price());
        book.setCondition(req.condition());
        book.setDescription(req.description());
        book.setOwner(owner);
        book.setStatus(BookStatus.ACTIVE);
        book.setLat(req.lat());
        book.setLng(req.lng());
        bookRepository.save(book);
        return BookResponse.from(book);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteBook(@PathVariable Long id){

        Book existing = bookRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(NOT_FOUND, "Book not found"));

        if(!isOwner(existing)) {
            throw new ResponseStatusException(FORBIDDEN, "Not your book");
        }
        bookRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public BookResponse updateBook(@PathVariable Long id, @Valid @RequestBody BookUpdateRequest updated){

        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found " + id));

        if (!isOwner(existing)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your book");
        }

        existing.setTitle(updated.title());
                    existing.setAuthor(updated.author());
                    existing.setCity(updated.city());
                    existing.setPrice(updated.price());
                    existing.setCondition(updated.condition());
                    existing.setDescription(updated.description());
                    existing.setPhotoUrl(updated.photoUrl());
                    bookRepository.save(existing);
                    return BookResponse.from(existing);

    }

    private boolean isOwner(Book book) {
        String email = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return book.getOwner() != null && book.getOwner().getEmail().equals(email);
    }

    private String currentEmail(){
        return (String) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
    }

    @GetMapping("/{id}")
    public BookResponse getBook(@PathVariable Long id){
        return bookRepository.findById(id)
                .map(BookResponse::from)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Book not found"));
    }

    @GetMapping("/my")
    public List<BookResponse> myBooks(){
        String email = currentEmail();
        return bookRepository.findAllByOwnerEmail(email).stream()
                .map(BookResponse::from)
                .toList();
    }

    @GetMapping("/nearby")
    public List<BookResponse> nearby(@RequestParam double lat,
                                     @RequestParam double lng,
                                     @RequestParam(defaultValue = "5000") int radius){
        return bookRepository.findByNearby(lat, lng, radius).stream()
                .map(BookResponse::from)
                .toList();
    }
}
