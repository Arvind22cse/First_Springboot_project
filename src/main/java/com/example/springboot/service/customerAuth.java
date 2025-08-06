package com.example.springboot.service;
import com.example.springboot.repository.userRepo;
import com.example.springboot.serviceAbstraction.authAbstraction;

public class customerAuth extends authAbstraction {
    userRepo user;

    public customerAuth(userRepo user) {
        this.user = user;
    }
    @Override
    public boolean login(String userName,String password){
        if(user.isUser(userName.toLowerCase(),password)){
            System.out.println("User Logged in");
            return true;
        }
        System.out.println("User not found");
        return false;
    }
    @Override
    public void signup(String userName,String password){
       if(user.createUser(userName,password)){
           System.out.println("user created");
           return;
       }
        System.out.println("user can't created");
    }
}
