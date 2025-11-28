package co.istad.homework1.service;

import co.istad.homework1.base.BasedMessage;
import co.istad.homework1.dto.UserRequest;
import co.istad.homework1.dto.UserRequestUpdate;
import co.istad.homework1.dto.UserResponse;

import java.util.List;

public interface UserService {
    List<UserResponse> getAllUsers();
    UserResponse getUserById(String id);
    UserResponse createUser(UserRequest userRequest);
    UserResponse updateUserById(String id, UserRequestUpdate userRequestUpdate);
    BasedMessage deleteUserById(String id);
    BasedMessage deleteHardUserById(String id);
}
