package mate.academy.bookingapp.service.impl;

import lombok.RequiredArgsConstructor;
import mate.academy.bookingapp.dto.UserDto;
import mate.academy.bookingapp.dto.UserRegistrationRequestDto;
import mate.academy.bookingapp.exception.EntityNotFoundException;
import mate.academy.bookingapp.exception.RegistrationException;
import mate.academy.bookingapp.mapper.UserMapper;
import mate.academy.bookingapp.model.Role;
import mate.academy.bookingapp.model.RoleName;
import mate.academy.bookingapp.model.User;
import mate.academy.bookingapp.repository.RoleRepository;
import mate.academy.bookingapp.repository.UserRepository;
import mate.academy.bookingapp.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Override
    public UserDto register(UserRegistrationRequestDto requestDto)
            throws RegistrationException {
        if (userRepository.existsByEmail(requestDto.email())) {
            throw new RegistrationException("User with email: "
                    + requestDto.email() + " already exists");
        }
        User user = userMapper.toModel(requestDto);
        user.setPassword(passwordEncoder.encode(requestDto.password()));
        Role role = roleRepository.findRoleByName(RoleName.CUSTOMER)
                .orElseThrow(() -> new EntityNotFoundException("Role with name: "
                        + RoleName.CUSTOMER + " not found"));
        user.getRoles().add(role);
        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

}
