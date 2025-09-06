package com.luv2code.springboot.todos.Controller;

import com.luv2code.springboot.todos.Request.AuthenticationRequest;
import com.luv2code.springboot.todos.Request.RegisterRequest;
import com.luv2code.springboot.todos.Response.AuthenticationResponse;
import com.luv2code.springboot.todos.Service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication REST API Endpoints",description = "Operations related to register and login")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @Operation(summary = "Register a user",description = "Create new user in database")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest request) throws Exception{
        authenticationService.register(request);
    }

    @Operation(summary = "Login a user",description = "Login a user by giving email and password")
    @ResponseStatus(HttpStatus.OK)
    @PostMapping("/login")
    public AuthenticationResponse login(@Valid @RequestBody AuthenticationRequest request){
        return authenticationService.login(request);
    }
}
