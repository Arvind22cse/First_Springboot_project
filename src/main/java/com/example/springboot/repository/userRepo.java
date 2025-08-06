package com.example.springboot.repository;

import com.example.springboot.model.UserModel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class userRepo {
    HashMap<Integer,UserModel> userDb;
    public userRepo(){
        userDb=new HashMap<>();
        userDb.put(1,new UserModel("Arvind","123"));
        userDb.put(2,new UserModel("Deepak","12345"));

    }
    public boolean isUser(String userName,String password){
        for(UserModel user:userDb.values()){
            if(user.getUserName().equals(userName) && user.getPassword().equals(password)){
                return true;
            }
        }
        return false;
    }
    public boolean createUser(String userName,String password){
        int newId=userDb.size()+1;
        userDb.put(newId,new UserModel(userName,password));
        return true;
    }
}
