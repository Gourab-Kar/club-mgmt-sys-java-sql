package com.clubmgmtsys.runner;

import com.clubmgmtsys.service.UserServices;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class UserDataRunner implements CommandLineRunner {

    private final UserServices userServices;

    public UserDataRunner(UserServices userServices){
        this.userServices = userServices;
    }

    @Override
    public void run(String...args) throws Exception{
        userServices.initAndReadUserData();
    }
}
