package co.istad.homework1;

import co.istad.homework1.domain.User;
import co.istad.homework1.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class Homework1ApplicationTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void findUserByName(){
        User user = userRepository.findUserByName("test1@test.com");
        System.out.println("User's name: " + user.getName());
    }

    @Test
    void filterUserByName(){
        List<User> users = userRepository.filterByName("test1@test.com");
        users.forEach(user -> System.out.println("User's name: " +user.getName()));
    }
}
