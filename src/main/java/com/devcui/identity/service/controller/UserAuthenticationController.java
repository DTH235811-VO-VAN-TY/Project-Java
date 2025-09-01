package com.devcui.identity.service.controller;

import com.devcui.identity.service.dto.request.ApiResponse;
import com.devcui.identity.service.dto.request.AuthenticationRequest;
import com.devcui.identity.service.dto.response.AuthenticationResponse;
import com.devcui.identity.service.entity.User;
import com.devcui.identity.service.service.UserAuthenticationService;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserAuthenticationController {
    UserAuthenticationService userAuthenticationService;
    @PostMapping("/log-in")
    ApiResponse<AuthenticationResponse> authenticate (@RequestBody AuthenticationRequest request){
        boolean result = userAuthenticationService.authenticate(request);
        return ApiResponse.<AuthenticationResponse>builder()
                .result(AuthenticationResponse.builder()
                        .authenticated(result)
                        .build())
                .build();
    }
}
