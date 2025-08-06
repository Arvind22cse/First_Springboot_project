package com.example.springboot.service;
import com.example.springboot.repository.userRepo;
public class customerAuth {
    userRepo user;

    public customerAuth(userRepo user) {
        this.user = user;
    }
    public boolean login(String userName,String password){
        if(user.isUser(userName.toLowerCase(),password)){
            System.out.println("User Logged in");
            return true;
        }
        System.out.println("User not found");
        return false;
    }
    public void signup(String userName,String password){
       if(user.createUser(userName,password)){
           System.out.println("user created");
           return;
       }
        System.out.println("user can't created");
    }
}
