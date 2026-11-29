package com.payflow.payflow.controller;

import com.payflow.payflow.dto.CreateUserRequest;
import com.payflow.payflow.dto.UserResponse;
import com.payflow.payflow.entity.User;
import com.payflow.payflow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payflow/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse registerUser(
            @Valid @RequestBody CreateUserRequest request) {

        User user = userService.registerUser(
                request.name(),
                request.email(),
                request.password()
        );

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt()
        );
    }
}