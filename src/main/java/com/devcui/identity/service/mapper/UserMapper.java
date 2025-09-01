package com.devcui.identity.service.mapper;

import com.devcui.identity.service.dto.request.UserCreationRquest;
import com.devcui.identity.service.dto.request.UserUpdateRequest;
import com.devcui.identity.service.dto.response.UserResponse;
import com.devcui.identity.service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRquest request);
    UserResponse toUserResponse(User user);
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
