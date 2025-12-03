package co.istad.homework1.service;

import co.istad.homework1.base.BasedMessage;
import co.istad.homework1.domain.User;
import co.istad.homework1.dto.FilterDto;
import co.istad.homework1.dto.UserRequest;
import co.istad.homework1.dto.UserRequestUpdate;
import co.istad.homework1.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    Page<UserResponse> findAll(int page, int size);
    Page<UserResponse> filter(FilterDto filter, int page, int size);
    UserResponse getUserById(String id);
    UserResponse createUser(UserRequest userRequest);
    UserResponse updateUserById(String id, UserRequestUpdate userRequestUpdate);
    BasedMessage deleteUserById(String id);
    BasedMessage deleteHardUserById(String id);
}
