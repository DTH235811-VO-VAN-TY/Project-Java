package com.devcui.identity.service.service;

import com.devcui.identity.service.dto.request.UserCreationRquest;
import com.devcui.identity.service.dto.request.UserUpdateRequest;
import com.devcui.identity.service.dto.response.UserResponse;
import com.devcui.identity.service.entity.User;
import com.devcui.identity.service.exception.AppException;
import com.devcui.identity.service.exception.ErrorCode;
import com.devcui.identity.service.mapper.UserMapper;
import com.devcui.identity.service.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {
     UserRepository userRepository;
     UserMapper userMapper;

    public User createUser(UserCreationRquest request){
        if(userRepository.existsByUsername(request.getUsername())){
            throw new AppException(ErrorCode.USER_EXISTED);
        }
        User user = userMapper.toUser(request);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        return userRepository.save(user);
    }
    public UserResponse updateUser(Long userId,UserUpdateRequest request){
        User user =  userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));
        userMapper.updateUser(user,request);
        return userMapper.toUserResponse(userRepository.save(user));
    }
    public void deleteUser(Long usersId){
           userRepository.deleteById(usersId);
    }
    public List<User> getUsers(){
        return userRepository.findAll();
    }
    public UserResponse getUser(Long id){
       return  userMapper.toUserResponse(userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found")));
    }
}
