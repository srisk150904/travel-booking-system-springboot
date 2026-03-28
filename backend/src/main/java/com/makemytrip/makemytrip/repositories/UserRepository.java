package com.makemytrip.makemytrip.repositories;
import com.makemytrip.makemytrip.models.Users;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<Users,String>{
    Optional<Users> findByEmail(String email);
}
