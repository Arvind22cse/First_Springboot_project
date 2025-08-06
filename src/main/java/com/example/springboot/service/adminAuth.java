package com.example.springboot.service;

public class adminAuth {
    private String adminName="admin";
    private String adminpassword="admin23";
    public boolean login(String userName,String password){
        if (userName.equals(adminName) && password.equals(adminpassword)) {

            System.out.println("Admin logged-in successfully");
            return true;
        }
        System.out.println("Not valid-admin");
        return false;
    }
}
