package com.SafeAccess.controller;

import com.SafeAccess.entity.User;
import com.SafeAccess.payload.JWTTokenDto;
import com.SafeAccess.payload.LoginDto;
import com.SafeAccess.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/signUp")
    public ResponseEntity<Object>userSignUp(@RequestBody User user){
        User savedUser = userService.userSignUp(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
    @PostMapping("/signIn")
    public ResponseEntity<Object>userSignIn(@RequestBody LoginDto loginDto){
        String jwtToken = userService.userSignIn(loginDto);
        if (jwtToken!=null){
            JWTTokenDto tokenDto = new JWTTokenDto();
            tokenDto.setToken(jwtToken);
            tokenDto.setTokenType("JWT");
            return new ResponseEntity<>(tokenDto,HttpStatus.OK);
        }
        return new ResponseEntity<>("Invalid Username/Password",HttpStatus.UNAUTHORIZED);
    }
    @PostMapping("/message")
    public String getMessage(){
        return "hello";
    }
}
