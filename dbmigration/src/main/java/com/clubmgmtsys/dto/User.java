package com.clubmgmtsys.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {
    public enum UserType {
        tech,
        member
    };

    private String userId;
    private String userCredId;
    private String firstName;
    private String lastName;
    private String gender = "";
    private LocalDateTime dateOfBirth;
    private String emailId;
    private String phoneNo;
    private Address address;
    private boolean isActive;
    private boolean isAlive;
    private LocalDateTime updatedDate;
    private String photoId;
    private UserType userType;

}
