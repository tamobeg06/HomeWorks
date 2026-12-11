package org.example;


public class Main {
    public static void main(String[] args) {

        User user1 = new User();
        user1.setUserName("Tamo");
        user1.setPassword("test1234");
        user1.setAge(29);

        user1.validateUser();

        User user2 = new User();
        user2.setUserName("Sandro");
        user2.setPassword("123");
        user2.setAge(3);

        user2.validateUser();
    }
}
