package mate.academy.bookingapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mate.academy.bookingapp.dto.UserDto;
import mate.academy.bookingapp.dto.UserLoginDto;
import mate.academy.bookingapp.dto.UserLoginRequestDto;
import mate.academy.bookingapp.dto.UserRegistrationRequestDto;
import mate.academy.bookingapp.exception.RegistrationException;
import mate.academy.bookingapp.security.AuthenticationService;
import mate.academy.bookingapp.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(
        name = "Authentication",
        description = "Endpoints for user registration and authentication"
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthenticationController {
    private final UserService userService;
    private final AuthenticationService authenticationService;

    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account with the provided registration details"
    )
    @PostMapping("/registration")
    public UserDto register(@Valid @RequestBody UserRegistrationRequestDto request)
            throws RegistrationException {
        return userService.register(request);
    }

    @Operation(
            summary = "Authenticate a user",
            description = "Authenticates a user account with the provided details"
    )
    @PostMapping("/login")
    public UserLoginDto login(@RequestBody @Valid UserLoginRequestDto request) {
        return authenticationService.authenticate(request);
    }
}
