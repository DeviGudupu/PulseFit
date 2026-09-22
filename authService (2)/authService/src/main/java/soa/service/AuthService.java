package soa.service;

import org.springframework.stereotype.Service;
@Service
public class AuthService {

    public boolean validateUser(String email, String password) {

        return email != null && !email.isBlank()
                && password != null && !password.isBlank();
    }
}