package com.example.session08_spring_security.controller;

import com.example.session08_spring_security.model.entity.User;
import com.example.session08_spring_security.model.entity.dto.UserDTO;
import com.example.session08_spring_security.model.entity.response.UserLoginResponse;
import com.example.session08_spring_security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserDTO userDTO){
        User user = userService.register(userDTO);
        if(user==null){
            return new ResponseEntity<>("User name existed, register failed! ",HttpStatus.BAD_REQUEST);
        }else {
            return new ResponseEntity<>("User registered successfully!",HttpStatus.CREATED);
        }
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDTO userDTO){
        UserLoginResponse userLoginResponse = userService.login(userDTO);
        if(userLoginResponse==null){
            return new ResponseEntity<>("Invalid username or password! ",HttpStatus.BAD_REQUEST);
        }else {
            return new ResponseEntity<>(userLoginResponse,HttpStatus.OK);
        }
    }


}
