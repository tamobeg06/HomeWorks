package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int productPrice = 150; // პირველი ამოცანა

        if (productPrice >= 100) {
            System.out.println(productPrice * 0.9 + " ლარი");
        }
        else {
            System.out.println(productPrice + " ლარი");
        }

        String correctUserName = "Tamo"; // მეორე ამოცანა
        String correctPassword = "test123";
        String userName = "Tamuna";
        String password = "test123";

        if (userName.equals(correctUserName) && password.equals(correctPassword)) {
            System.out.println("Login Successful");
        }
        else {
            System.out.println("Invalid username or password");
        }

        int[] testResults = {1, 0, 1, 1, 0}; // მესამე ამოცანა
        int passed = 0;
        int failed = 0;
        for (int i = 0; i < testResults.length; i++) {
            if (testResults[i] == 1) {
                passed++;
            } else {
                failed++;
            }
        }
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);




        String Status = "NEW"; // მეოთხე ამოცანა
        switch (Status){
            case "NEW":
                System.out.println("Order recieved");
                break;
            case "PROCESSING":
                System.out.println("Order is being prepared");
                break;
            case "SHIPPED":
                System.out.println("Order is on the way");
                break;
            case "DELIVERED":
                System.out.println("Order delivered");
                break;
            default:
                System.out.println("Unknown status");

        }


        String word = "HomeWork"; // მეხუთე ამოცანა

        // 1. ხმოვანი ასოების დათვლა
        int count = 0;

        for (int i = 0; i < word.length(); i++) {

            if (word.charAt(i) == 'a' ||
                    word.charAt(i) == 'e' ||
                    word.charAt(i) == 'i' ||
                    word.charAt(i) == 'o' ||
                    word.charAt(i) == 'u') {

                count++;
            }
        }

        System.out.println("ხმოვანი ასოების რაოდენობა: " + count);





    }





}




