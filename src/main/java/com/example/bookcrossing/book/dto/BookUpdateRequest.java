package com.example.bookcrossing.book.dto;

import com.example.bookcrossing.book.BookCondition;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record BookUpdateRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank @Size(max = 100) String author,
        @NotBlank @Size(max = 100) String city,
        @PositiveOrZero Integer price,
        BookCondition condition,
        @Size(max = 1000) String description,
        @Size(max = 500) String photoUrl,
        Double lat,
        Double lng
) {}
