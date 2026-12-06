package mate.academy.bookingapp.mapper;

import mate.academy.bookingapp.config.MapperConfig;
import mate.academy.bookingapp.dto.UserDto;
import mate.academy.bookingapp.dto.UserRegistrationRequestDto;
import mate.academy.bookingapp.model.User;
import org.mapstruct.Mapper;

@Mapper(config = MapperConfig.class)
public interface UserMapper {
    User toModel(UserRegistrationRequestDto userDto);

    UserDto toDto(User user);
}
