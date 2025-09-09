package com.SafeAccess.services;

import com.SafeAccess.entity.User;
import com.SafeAccess.payload.LoginDto;

public interface UserService {
    User userSignUp(User user);

    String userSignIn(LoginDto loginDto);
}
