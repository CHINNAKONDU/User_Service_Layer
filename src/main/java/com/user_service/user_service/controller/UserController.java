package com.user_service.user_service.controller;

import com.user_service.user_service.dto.UserRequest;
import com.user_service.user_service.dto.UserResponse;
import com.user_service.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/user")
public class UserController {
    private final UserService userService;

    //201
    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request){
        UserResponse response  =userService.createUser(request);
        return ResponseEntity
                .status(HttpStatus.CREATED).body(response);
    }
    //200
    @GetMapping("/get/All")
    public  ResponseEntity<List<UserResponse>> getAll(){
        return ResponseEntity.ok(userService.getAllUsers());
    }
    //200
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id ){
        return ResponseEntity.ok(userService.getById(id));
    }
    //
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id ,
                                                   @Valid @RequestBody UserRequest request){
        return  ResponseEntity.ok(userService.updateUser(id,request));
    }

    @DeleteMapping("/{id}")

    public ResponseEntity<UserResponse> deleteid(@PathVariable Long id){
        userService.deleteByid(id);
        return ResponseEntity.noContent().build();
    }



}
