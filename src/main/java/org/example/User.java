package org.example;

public class User {

    private String userName;
    private String password;
    private int age;

    public void setAge(int age) {
        this.age = age;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUserName(String userName) {

        this.userName = userName;
    }

    public void validateUser() {

        if (userName != null && !userName.isEmpty()
                && age >= 18
                && password != null &&  password.length() >= 8 ){
            System.out.println("User validation passed");
        }
        else {
            System.out.println("User validation failed");
        }

    }
}
