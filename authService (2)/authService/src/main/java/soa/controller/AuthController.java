package soa.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import soa.model.LoginRequest;
import soa.model.LoginResponse;
import soa.service.AuthService;
import soa.service.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        boolean valid = authService.validateUser(
                request.getEmail(),
                request.getPassword());

        if (!valid) {
            return ResponseEntity.status(401)
                    .body("Invalid email or password");
        }

        String token = jwtService.generateToken(request.getEmail());

        return ResponseEntity.ok(
                new LoginResponse("Login Successful", token));
    }
    @GetMapping("/profile")
    public ResponseEntity<?> profile() {
        return ResponseEntity.ok("JWT authentication successful");
    }
}