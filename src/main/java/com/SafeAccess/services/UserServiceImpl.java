package com.SafeAccess.services;

import com.SafeAccess.entity.User;
import com.SafeAccess.exception.UserExitsException;
import com.SafeAccess.payload.LoginDto;
import com.SafeAccess.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    private UserRepository userRepository;
    private JwtService jwtService;

    public UserServiceImpl(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @Override
    public User userSignUp(User user) {
        Optional<User> byUsername = userRepository.findByUsername(user.getUsername());
        if (byUsername.isPresent()){
            throw new UserExitsException("User Exits With This Username");
        }
        Optional<User> byEmailId = userRepository.findByEmailId(user.getEmailId());
        if (byEmailId.isPresent()){
            throw new UserExitsException("User Exits With This EmailId");
        }
        String hashpw = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt(10));
        user.setPassword(hashpw);
        User savedUser = userRepository.save(user);

        return savedUser;
    }

    @Override
    public String userSignIn(LoginDto loginDto) {
        Optional<User> byUsername = userRepository.findByUsername(loginDto.getUsername());
        if (byUsername.isPresent()){
            User user = byUsername.get();
            if (BCrypt.checkpw(loginDto.getPassword(), user.getPassword())){
                return jwtService.generateToken(user.getUsername());
            }

        }
        return null;
    }
}
