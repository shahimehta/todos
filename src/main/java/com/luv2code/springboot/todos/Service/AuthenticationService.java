package com.luv2code.springboot.todos.Service;

import com.luv2code.springboot.todos.Request.AuthenticationRequest;
import com.luv2code.springboot.todos.Request.RegisterRequest;
import com.luv2code.springboot.todos.Response.AuthenticationResponse;

public interface AuthenticationService {
    void register(RegisterRequest input) throws Exception;
    AuthenticationResponse login(AuthenticationRequest request);
}
