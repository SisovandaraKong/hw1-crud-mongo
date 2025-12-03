package co.istad.homework1.service.impl;

import co.istad.homework1.base.BasedMessage;
import co.istad.homework1.domain.User;
import co.istad.homework1.dto.FilterDto;
import co.istad.homework1.dto.UserRequest;
import co.istad.homework1.dto.UserRequestUpdate;
import co.istad.homework1.dto.UserResponse;
import co.istad.homework1.filter.FilteringFactory;
import co.istad.homework1.mapper.UserMapper;
import co.istad.homework1.repository.UserRepository;
import co.istad.homework1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> findAll(int page, int size) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> users = userRepository.findAll(pageable);

        return users.map(userMapper::toUserResponse);
    }

    @Override
    public Page<UserResponse> filter(FilterDto filter, int page, int size) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> filteredCourses = userRepository.findAllWithFilter(User.class,
                FilteringFactory.parseFromParams(filter.filter(), User.class), pageable);
        return filteredCourses.map(userMapper::toUserResponse);
    }

    @Override
    public UserResponse getUserById(String id) {
        User user = userRepository.findById(id).filter(user1 -> !user1.getIsDeleted())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return userMapper.
                toUserResponse(user);
    }


    @Override
    public UserResponse createUser(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        User user = userMapper.fromUserRequest(userRequest);
        user.setIsDeleted(false);

        user = userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public UserResponse updateUserById(String id, UserRequestUpdate userRequestUpdate) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        userMapper.toUserUpdate(userRequestUpdate, user);
        user = userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public BasedMessage deleteUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        user.setIsDeleted(true);
        userRepository.save(user);
        return new BasedMessage("User deleted successfully");
    }

    @Override
    public BasedMessage deleteHardUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        userRepository.deleteById(id);
        return new BasedMessage("User permanently deleted successfully");
    }
}
