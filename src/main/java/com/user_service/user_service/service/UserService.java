package com.user_service.user_service.service;

import com.user_service.user_service.dto.UserRequest;
import com.user_service.user_service.dto.UserResponse;
import com.user_service.user_service.entity.User;
import com.user_service.user_service.exception.DuplicateEmailException;
import com.user_service.user_service.exception.UserNotFoundException;
import com.user_service.user_service.repository.UserRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UserRespository userRespository;

    //trim email amd convert to upper case to lower case ;




    @Transactional
    public UserResponse createUser(UserRequest request) {
        String email = normalizeEmail(request.getEmail());
        if (userRespository.existsByEmail(email)) {
            throw new DuplicateEmailException("User email is already exists :" + email);
        }
        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setPhone(request.getPhone());

        User savedUser = userRespository.save(user);
        return mapToresponse(savedUser);

    }

    public List<UserResponse> getAllUsers(){
        return userRespository.findAll()
                .stream()
                .map(this::mapToresponse)
                .toList();
    }

    // get user by id

    public UserResponse getById(Long id){
        User user = userRespository .findById(id)
                .orElseThrow(()->
                        new UserNotFoundException("User not found with id :" + id));
        return mapToresponse(user);
    }

    //update user
    @Transactional
    public UserResponse updateUser(Long id,UserRequest  request){
        User user = userRespository.findById(id).
                orElseThrow(()-> new UserNotFoundException("User not founded with id :"+ id));
                String email =normalizeEmail(request.getEmail());
        if(userRespository.existsByEmailAndIdNot(email,id)){
            throw  new DuplicateEmailException("Already used by email another user:" + email);
        }
        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setPhone(request.getPhone());
        User updatedUser = userRespository.save(user);
        return mapToresponse(updatedUser);
    }

    @Transactional
    public void deleteByid(Long id){
        User user =userRespository.findById(id).orElseThrow(()->
                new UserNotFoundException("User not found with id :" + id));
        userRespository.delete(user);

    }

    private String normalizeEmail(String email){
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private UserResponse mapToresponse(User user){
        return new UserResponse (
        user.getId(),
        user.getName(),
        user.getEmail(),
        user.getPhone()
        );
    }

}
