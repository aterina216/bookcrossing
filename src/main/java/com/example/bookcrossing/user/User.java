package com.example.bookcrossing.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @JsonIgnore
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(nullable = false, unique = true, length = 50)
    private String nickname;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(name = "avatar_url", length = 500)
    private String avatarUrl;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    public User() {}

    public User(String email, String passwordHash, String nickname,
                String firstName, String lastName, String city) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.nickname = nickname;
        this.firstName = firstName;
        this.lastName = lastName;
        this.city = city;
    }

    public Long getId() { return  id; }
    public String getEmail() { return  email; }
    public String getPasswordHash() { return  passwordHash; }
    public String getNickname() { return nickname; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return  lastName; }
    public String getCity() { return  city; }
    public String getAvatarUrl() { return avatarUrl; }
    public Instant getCreatedAt() {return  createdAt; }

    public void setEmail(String email) { this.email = email; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setCity(String city) { this.city = city; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
}
