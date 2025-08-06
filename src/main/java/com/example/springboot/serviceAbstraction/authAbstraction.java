package com.example.springboot.serviceAbstraction;

abstract public class authAbstraction {
    abstract public boolean login(String userName,String password);
    public void signup(String userName,String password){
        System.out.println("This method is not available to the admin");
    }
}
