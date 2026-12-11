package org.example;

public class Main {
    public static void main(String[] args) {

        Admin admin = new Admin();
        admin.username = "Tamo";

        admin.displayRole();
        admin.checkAccess();
    }
}
