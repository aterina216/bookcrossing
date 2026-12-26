package com.example.bookcrossing.auth;

import com.example.bookcrossing.user.User;
import com.example.bookcrossing.user.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository,
                          BCryptPasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        if (userRepository.existsByEmail(request.email)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("email", "Email already registered"));
        }
        if (userRepository.existsByNickname(request.nickname)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("nickname", "Nickname already taken"));
        }

        String hash = passwordEncoder.encode(request.password());
        User user = new User(
                request.email(),
                hash,
                request.nickname(),
                request.firstName(),
                request.lastName(),
                request.city()
        );
        userRepository.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("email", user.getEmail());
        response.put("nickname", user.getNickname());
        response.put("firstName", user.getFirstName());
        response.put("lastName", user.getLastName());
        response.put("city", user.getCity());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    public record RegisterRequest(
            @Email(message = "Invalid email format")
            @NotBlank(message = "Email is required")
            String email,

            @NotBlank(message = "Password is required")
            @Size(min = 6, message = "Password must be at least 6 characters")
            String password,

            @NotBlank(message = "Nickname is required")
            @Size(max = 50, message = "Nickname too long")
            String nickname,

            @NotBlank(message = "First name is required")
            @Size(max = 100, message = "First name too long")
            String firstName,

            @Size(max = 100, message = "Last name too long")
            String lastName,

            @NotBlank(message = "City is required")
            @Size(max = 100, message = "City too long")
            String city
    ) {}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        var userOpt = userRepository.findByEmail(loginRequest.email());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid email or password"));
        }

        User user= userOpt.get();
        if(!passwordEncoder.matches(loginRequest.password(), user.getPasswordHash())){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid email or password"));
        }

        String token = jwtService.generateToken(user.getEmail());
        return ResponseEntity.ok(Map.of(
                "token", token,
                "email", user.getEmail(),
                "nickname", user.getNickname()
        ));
    }

    public record LoginRequest(String email, String password) {}
}
