package org.example;

public class Main {
    public static void main(String[] args) {

        Admin admin = new Admin();
        admin.userName = "Tamo";
        admin.email = "test@test.ge";

        admin.displayUserInfo();
        admin.deleteUser(admin.userName);
    }
}
