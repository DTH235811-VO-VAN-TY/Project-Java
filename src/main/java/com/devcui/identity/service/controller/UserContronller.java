package com.devcui.identity.service.controller;

import com.devcui.identity.service.dto.request.ApiResponse;
import com.devcui.identity.service.dto.request.UserCreationRquest;
import com.devcui.identity.service.dto.request.UserUpdateRequest;
import com.devcui.identity.service.dto.response.UserResponse;
import com.devcui.identity.service.entity.User;
import com.devcui.identity.service.service.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class UserContronller {
    UserService userService;

   @PostMapping
    ApiResponse<User> createUser(@RequestBody @Valid UserCreationRquest request)
   {
       ApiResponse<User> apiResponse = new ApiResponse<>();
       apiResponse.setResult(userService.createUser(request));
       return apiResponse;
   }
   @GetMapping
    List<User>getUsers(){
        return userService.getUsers();
   }
  @GetMapping("/{usersId}")
    ApiResponse<UserResponse> getUser(@PathVariable("usersId") Long usersId){
       ApiResponse<UserResponse> apiResponse = new ApiResponse<>();
       apiResponse.setResult(userService.getUser(usersId));
        return apiResponse;
  }
  @PutMapping("/{usersId}")
    ApiResponse<UserResponse> updateUser(@PathVariable("usersId") Long userId,@RequestBody @Valid UserUpdateRequest request){
      ApiResponse<UserResponse> apiResponse = new ApiResponse<>();
      apiResponse.setResult(userService.updateUser(userId,request));
        return apiResponse;
  }
  @DeleteMapping("/{usersId}")
    String deleteUser(@PathVariable Long usersId){
     userService.deleteUser(usersId);
      return "User has been deleted";
  }
}
