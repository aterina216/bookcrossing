package com.example.bookcrossing.book;
import com.example.bookcrossing.user.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;


import java.time.Instant;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title too long")
    private String title;

    @Column(nullable = false)
    @NotBlank(message = "Author is requied")
    @Size(max = 100, message = "Author too long")
    private String author;

    @Column(nullable = false)
    @NotBlank(message = "City is required")
    @Size(max = 100, message = "City too long")
    private String city;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "price")
    @PositiveOrZero(message = "Price must be zero or positive")
    private Integer price;

    @Enumerated(EnumType.STRING)
    @Column(name = "book_condition")
    private BookCondition condition;

    @Column(length = 1000)
    @Size(max = 1000, message = "Description too long")
    private String description;

    @Column(name = "photo_url")
    @Size(max = 500, message = "Photo URL too long")
    private String photoUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookStatus status = BookStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    @Column(name = "lat")
    private Double lat;

    @Column(name = "lng")
    private Double lng;


    public Book(String title, String author, String city){
        this.title = title;
        this.author = author;
        this.city = city;
    }

    public Book() {}

    public Long getId() {return id;}
    public String getTitle() {return title;}
    public String getAuthor() {return author;}
    public String getCity() {return city;}
    public Instant getCreatedAt() {return createdAt;}
    public Integer getPrice() {return price;}
    public BookCondition getCondition() {return condition;}
    public String getDescription() {return description;}
    public String getPhotoUrl() {return photoUrl;}
    public BookStatus getStatus() {return status;}
    public User getOwner() { return owner; }
    public Double getLat() { return  lat; }
    public Double getLng() { return  lng; }

    public void setTitle(String title) {this.title = title;}
    public void setAuthor(String author) {this.author = author;}
    public void setCity(String city) {this.city = city;}
    public void setPrice(Integer price) {this.price = price;}
    public void setCondition(BookCondition condition) {this.condition = condition;}
    public void setDescription(String description) {this.description = description;}
    public void setPhotoUrl(String photoUrl) {this.photoUrl = photoUrl;}
    public void setStatus(BookStatus status) {this.status = status;}
    public void setOwner(User owner) { this.owner = owner; }
    public void setLat(Double lat) { this.lat = lat; }
    public void setLng(Double lng) { this.lng = lng; }
}
