package com.example.bookcrossing.book.dto;

import com.example.bookcrossing.book.Book;
import com.example.bookcrossing.book.BookCondition;
import com.example.bookcrossing.book.BookStatus;

import java.time.Instant;

public record BookResponse(
        Long id, String title, String author, String city,
        Integer price, BookCondition condition, String description,
        String photoUrl, BookStatus status,
        Long ownerId, String ownerNickname,
        Double lat, Double lng,
        Instant createdAt
) {
    public static BookResponse from(Book b) {
        return new BookResponse(
                b.getId(),
                b.getTitle(),
                b.getAuthor(),
                b.getCity(),
                b.getPrice(),
                b.getCondition(),
                b.getDescription(),
                b.getPhotoUrl(),
                b.getStatus(),
                b.getOwner() != null ? b.getOwner().getId() : null,
                b.getOwner() != null ? b.getOwner().getNickname() : null,
                b.getLat(),
                b.getLng(),
                b.getCreatedAt()
        );
    }
}
