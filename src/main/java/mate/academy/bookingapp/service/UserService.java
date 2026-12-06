package mate.academy.bookingapp.service;

import mate.academy.bookingapp.dto.UserDto;
import mate.academy.bookingapp.dto.UserRegistrationRequestDto;
import mate.academy.bookingapp.exception.RegistrationException;

public interface UserService {
    UserDto register(UserRegistrationRequestDto requestDto) throws RegistrationException;
}
