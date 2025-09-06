package com.luv2code.springboot.todos.Util;

import com.luv2code.springboot.todos.Entity.User;

public interface FindAuthenticatedUser {
    User getAuthenticatedUser();
}
