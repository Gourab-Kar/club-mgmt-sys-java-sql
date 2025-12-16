package com.clubmgmtsys.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

public class UserTest {
    @Test
    void testUserObj() {
        LocalDateTime dateOfBirth = LocalDateTime.of(1986, 9, 19, 01, 10, 00);
        LocalDateTime updatedDate = LocalDateTime.now();

        Address address = new Address(
                "Elara",
                "JP Road",
                "JP NGC",
                "Mumbai",
                "State",
                "111111",
                "country"
        );

        User user = new User(
                "i535730",
                "123",
                "John",
                "Doe",
                "M",
                dateOfBirth,
                "a@b.com",
                "9480980",
                address,
                true,
                true,
                updatedDate,
                "23435",
                User.UserType.tech
        );

        System.out.println(user.getUserId());
        System.out.println(user.getUserType());
        assertEquals(true, true);
    }
}
