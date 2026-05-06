/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loginandreg2026;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author kieran.gordon
 */
class User 
{
    String username;
    String password;

    User(String username, String password) 
    {
        this.username = username;
        this.password = password;
    }
}

public class LoginAndReg2026 
{

    static ArrayList<User> users = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) 
    {

        while (true) 
        {
            System.out.println("1.Register");
            System.out.println("2.Login");
            System.out.println("3.Exit");
            System.out.print("Choose:");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) 
            {
                register();
            } 
            
            else if (choice == 2) 
            {
                login();
            } 
            
            else if (choice == 3) 
            {
                break;
            } 
            
            else 
            {
                System.out.println("Invalid choice");
            }
        }
    }

    static void register() 
    {
        System.out.print("Enter a username: ");
        String username = input.nextLine();

        System.out.print("Enter a password: ");
        String password = input.nextLine();

        users.add(new User(username, password));

        System.out.println("Registration successful");
    }

    static void login() 
    {
        System.out.print("Enter your username:");
        String username = input.nextLine();

        System.out.print("Enter your password:");
        String password = input.nextLine();

        for (User user : users) 
        {
            if (user.username.equals(username) && user.password.equals(password)) 
            {
                System.out.println("Login successful");
                return;
            }
        }

        System.out.println("Invalid login details, try again");
    }
}
