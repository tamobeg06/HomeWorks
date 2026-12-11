package org.example;

public class User {

    protected String userName;
    protected String email;


    public void displayUserInfo(){
        System.out.println("My name is: " + userName);
        System.out.println("my email is: " + email);
    }
}