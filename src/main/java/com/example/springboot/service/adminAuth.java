package com.example.springboot.service;

import com.example.springboot.serviceAbstraction.authAbstraction;

public class adminAuth extends authAbstraction {
    private String adminName="admin";
    private String adminpassword="admin23";
    @Override
    public boolean login(String userName,String password){
        if (userName.equals(adminName) && password.equals(adminpassword)) {

            System.out.println("Admin logged-in successfully");
            return true;
        }
        System.out.println("Not valid-admin");
        return false;
    }
}
