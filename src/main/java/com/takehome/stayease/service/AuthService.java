package com.takehome.stayease.service;


import java.util.Collections;
import com.takehome.stayease.dto.AuthResponse;
import com.takehome.stayease.dto.LoginRequest;
import com.takehome.stayease.dto.RegisterRequest;
import com.takehome.stayease.entity.User;
import com.takehome.stayease.enums.Role;
import com.takehome.stayease.exceptions.InvalidCredentialsException;
import com.takehome.stayease.exceptions.InvalidLoginCredentialsException;
import com.takehome.stayease.exceptions.ResourceNotFoundException;
import com.takehome.stayease.exceptions.UserAlreadyExistsException;
import com.takehome.stayease.repo.UserRepo;
import com.takehome.stayease.security.JwtService;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public  AuthService(UserRepo userRepo, JwtService jwtService) {
        this.userRepo = userRepo;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        
        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("User already exists");
        }
        if (!request.getEmail().contains("@")) {
            throw new InvalidCredentialsException("Invalid Email!");
        }
        
        if (!isValidPassword(request.getPassword())) {
            throw new InvalidCredentialsException("Invalid password format");
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        Role role = request.getRole() != null ? request.getRole() : Role.CUSTOMER;

        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPassword(encodedPassword);
        user.setRole(role);
                

        userRepo.save(user);

        String jwtToken = jwtService.generateToken(user);
        return AuthResponse.builder()
            .token(jwtToken)
            .build();
    }
    
    private boolean isValidPassword(String password) {
    
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        return password.matches(regex);
    }

    public AuthResponse loginUser(LoginRequest request){
        User user = userRepo.findByEmail(request.getEmail())
                    .orElseThrow(() -> new ResourceNotFoundException("User does not exist!"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new InvalidLoginCredentialsException("Invalid credentials");
        }
        
        String jwtToken = jwtService.generateToken(user);

        return AuthResponse.builder()
            .token(jwtToken)
            .build();
    }

    
    
    
}
