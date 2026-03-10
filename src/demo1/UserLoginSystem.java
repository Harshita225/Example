package demo1;

import java.util.Scanner;

public class UserLoginSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter username: ");
            String username = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (username == null || username.trim().isEmpty()) {
                throw new InvalidInputException("Username should not be empty");
            }

            if (password.length() < 6) {
                throw new InvalidInputException("Password must be at least 6 characters");
            }

           
            int x = 10;
            int y = 5;
            int result = x / y;   

     
            String str = null;
            System.out.println(str.length()); 

            System.out.println("Login successful");

        }
        catch (InvalidInputException e) {
            System.out.println("Invalid Input: " + e.getMessage());
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: Cannot divide by zero");
        }
        catch (NullPointerException e) {
            System.out.println("Null Pointer Exception: Object is null");
        }
        finally {
            System.out.println("Program execution completed");
        }
    }
}

