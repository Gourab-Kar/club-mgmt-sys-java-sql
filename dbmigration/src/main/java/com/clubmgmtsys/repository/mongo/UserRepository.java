package com.clubmgmtsys.repository.mongo;

import com.clubmgmtsys.dto.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface UserRepository extends MongoRepository <User, String> {

    List<User> findUserByUserId(String userId);
}
