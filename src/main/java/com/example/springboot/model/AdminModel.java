package com.example.springboot.model;

public class AdminModel {
    private String Adminname;
    private String password;

    public AdminModel(String adminname, String password) {
        Adminname = adminname;
        this.password = password;
    }

    public String getAdminname() {
        return Adminname;
    }

    public void setAdminname(String adminname) {
        Adminname = adminname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
