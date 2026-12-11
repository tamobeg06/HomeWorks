package org.example;

public class Admin extends org.example.User implements Access{

    @Override
    public void displayRole() {
        System.out.println( "Role: Admin");
    }

    @Override
    public void checkAccess() {
        System.out.println("Access granted");
    }
}
