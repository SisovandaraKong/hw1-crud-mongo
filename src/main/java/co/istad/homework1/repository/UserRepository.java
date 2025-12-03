package co.istad.homework1.repository;

import co.istad.homework1.domain.User;
import co.istad.homework1.filter.FilterableRepository;
import org.mapstruct.control.MappingControl;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String>, FilterableRepository<User> {
    Optional<User> findById(String id);

    boolean existsByEmail(String email);

    @Query("{name:  {$regex: ?0, $options: 'i'}}")
    // options: 'i' use for ignore case
    List<User> filterByName(String name);

    @Query(value = "{name: {$regex: ?0}}", fields = "{name: 1}")
    User findUserByName(String name);


}
