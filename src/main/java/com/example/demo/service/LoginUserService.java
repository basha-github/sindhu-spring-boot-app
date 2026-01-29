package com.example.demo.service;


import com.example.demo.entity.LoginUser;
import com.example.demo.entity.LoginUserRequest;
import com.example.demo.repo.LoginUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginUserService {


    @Autowired
    LoginUserRepo loginUserRepo;

    public void saveNewUser(LoginUser loginUser) {

        loginUserRepo.save(loginUser);
    }

    public List<LoginUser> fetchAllUsers() {

        return loginUserRepo.findAll();
    }

    public boolean checkUserIsValidOrNot(LoginUserRequest loginUserRequest) {

        List<LoginUser> allUsersList = loginUserRepo.findAll();


        for(LoginUser eachUser:allUsersList){

            if(loginUserRequest.getUsername().equals(eachUser.getUsername()) &&
                    loginUserRequest.getPassword().equals(eachUser.getPassword())){

                return true;
            }
        }

        return false;
    }
}
