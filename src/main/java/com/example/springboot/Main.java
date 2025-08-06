package com.example.springboot;

import com.example.springboot.repository.userRepo;
import com.example.springboot.service.adminAuth;
import com.example.springboot.service.customerAuth;
import com.example.springboot.serviceAbstraction.authAbstraction;

import java.util.Scanner;

import static java.lang.System.exit;

public class Main {
    static Scanner t = new Scanner(System.in);
    static int userLoggedIn = -1;
    public static void main(String[] args) {
        userRepo userRepo=new userRepo();
        customerAuth cusAuth=new customerAuth(userRepo);
        adminAuth adAuth=new adminAuth();
//        Scanner t=new Scanner(System.in);
        while (true){
            System.out.println("Choose 1 for user and 2 for admin");
            int option=t.nextInt();
            if (option==1){
                Auth(cusAuth);
                userLoggedIn = 1;
            }
            else if(option==2) {
                Auth(adAuth);
                userLoggedIn = 2;
            }
            else {
                System.out.println("1 0r 2");
                exit(0);
            }
        }
    }
    public  static void Auth(authAbstraction auth){
//        Scanner t=new Scanner(System.in);
        int op=t.nextInt();

        String un=t.next();
//        t.next();
        String pass=t.next();
        if(op==1){
            auth.login(un,pass);
        } else if (op==2) {
            auth.signup(un,pass);
        }
        else{
            return;
        }
    }
}
