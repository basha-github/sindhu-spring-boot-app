package com.example.demo.controller;


import com.example.demo.entity.LoginUser;
import com.example.demo.entity.LoginUserRequest;
import com.example.demo.service.LoginUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class LoginUserController {

    @Autowired
    LoginUserService loginUserService;

    @PostMapping("/tcs/bank/america/user/add")
    public String addNewUser(@RequestBody LoginUser loginUser){


        loginUserService.saveNewUser(loginUser);

        return "successfully saved new Student---->"+loginUser.getUsername();
    }

    @GetMapping("/tcs/bank/america/user/get/all")
    public List<LoginUser> getAllUsers(){

        return loginUserService.fetchAllUsers();
    }

    @GetMapping("/tcs/bank/america/isValidUser")
    public boolean checkLoginUser(@RequestParam String username,String password){

        LoginUserRequest loginUserRequest = new LoginUserRequest(username,password);

        return loginUserService.checkUserIsValidOrNot(loginUserRequest);
    }
}
