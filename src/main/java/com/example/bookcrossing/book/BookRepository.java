package com.example.bookcrossing.book;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository  extends JpaRepository<Book, Long> {
    List<Book> findAllByCity(String city);

    List<Book> id(Long id);

    List<Book> findAllByOwnerEmail(String email);

    @Query(value = """
        SELECT * FROM books 
        WHERE status = 'ACTIVE'
        AND lat IS NOT NULL 
        AND lng IS NOT NULL 
        AND (
        6371000 * 2 * ASIN(SQRT(
        POWER(SIN(RADIANS(lat - :lat) / 2), 2) + 
        COS(RADIANS(:lat)) * COS(RADIANS(lat)) * 
        POWER(SIN(RADIANS(lng - :lng) / 2), 2)
        ))
        ) <= :radius
        ORDER BY (
        6371000 * 2 * ASIN(SQRT(
        POWER(SIN(RADIANS(lat - :lat) / 2), 2) + 
        COS(RADIANS(:lat)) * COS(RADIANS(lat)) * 
        POWER(SIN(RADIANS(lng - :lng) / 2), 2)
        ))
        )
        LIMIT 10000
""", nativeQuery = true)
    List<Book> findByNearby(@Param("lat") double lat,
                            @Param("lng") double lng,
                            @Param("radius") int radius);

    List<Book> lng(Double lng);
}
