package co.istad.homework1.mapper;

import co.istad.homework1.domain.User;
import co.istad.homework1.dto.UserRequest;
import co.istad.homework1.dto.UserRequestUpdate;
import co.istad.homework1.dto.UserResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toUserResponse(User user);

    User fromUserRequest(UserRequest userRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUserUpdate(UserRequestUpdate userRequestUpdate, @MappingTarget User user);
}
