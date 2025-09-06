package com.luv2code.springboot.todos.Service;


import com.luv2code.springboot.todos.Request.PasswordUpdateRequest;
import com.luv2code.springboot.todos.Response.UserResponse;

public interface UserService {
    UserResponse getUserInfo();
    void deleteUser();

    void updatePassword(PasswordUpdateRequest passwordUpdateRequest);
}
