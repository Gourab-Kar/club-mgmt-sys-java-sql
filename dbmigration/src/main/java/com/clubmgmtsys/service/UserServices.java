package com.clubmgmtsys.service;

import com.clubmgmtsys.dto.User;
import com.clubmgmtsys.repository.mongo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

@Service
public class UserServices {
    private final UserRepository userRepository;

    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void initAndReadUserData(){
        List<User> users = userRepository.findAll();

        Iterator<User> userIterator = users.iterator();

        while (userIterator.hasNext()) {
            User user = userIterator.next();
            System.out.println(user.getUserId());
            System.out.println(user.getFirstName());
        }
    }
}
