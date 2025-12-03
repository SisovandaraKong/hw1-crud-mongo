package co.istad.homework1.controller;

import co.istad.homework1.dto.FilterDto;
import co.istad.homework1.dto.UserRequest;
import co.istad.homework1.dto.UserRequestUpdate;
import co.istad.homework1.dto.UserResponse;
import co.istad.homework1.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<UserResponse> findAll(@RequestParam(required = false, defaultValue = "0") int page
            , @RequestParam(required = false, defaultValue = "25") int size) {
        return userService.findAll(page, size);
    }


    @PostMapping("/filter")
    Page<UserResponse> filter(@RequestBody FilterDto filter,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "25") int size) {

        return userService.filter(filter, page, size);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getUserById(@PathVariable String id) {
        return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody @Valid UserRequest userRequest) {
        return new ResponseEntity<>(userService.createUser(userRequest), HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<?> updateUserById(@PathVariable String id,
                                            @RequestBody @Valid UserRequestUpdate userRequestUpdate) {
        return new ResponseEntity<>(userService.updateUserById(id, userRequestUpdate), HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteUserById(@PathVariable String id) {
        return new ResponseEntity<>(userService.deleteUserById(id), HttpStatus.OK);
    }

    @DeleteMapping("/hard-delete/{id}")
    public ResponseEntity<?> deleteHardUserById(@PathVariable String id) {
        return new ResponseEntity<>(userService.deleteHardUserById(id), HttpStatus.OK);
    }


}
