/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package login;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 *
 * @author RC_Student_lab
 */
public class Login {
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;
    
    // Store registered users (username as key, User object as value)
   private Map<String, User> registeredUsers = new HashMap<>();
    
    // Constructor
    public Login() {
        // Initialize with default values or empty strings
        this.username = "";
        this.password = "";
        this.cellPhoneNumber = "";
        this.firstName = "";
        this.lastName = "";
    }
    
    // User class to store user information
    private class User {
        String username;
        String password;
        String cellPhoneNumber;
        String firstName;
        String lastName;
        
        public User(String username, String password, String cellPhoneNumber, String firstName, String lastName) {
            this.username = username;
            this.password = password;
            this.cellPhoneNumber = cellPhoneNumber;
            this.firstName = firstName;
            this.lastName = lastName;
        }
    }
    
    // Method to check username format
    public boolean checkUserName(String username) {
        // Username must contain an underscore and be no more than 5 characters
        return username.contains("_") && username.length() <= 5;
    }
    
    // Method to check password complexity
    public boolean checkPasswordComplexity(String password) {
        // Password must be at least 8 characters, contain a capital letter, a number, and a special character
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        if (password.length() < 8) {
            return false;
        }
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasCapital = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        
        return hasCapital && hasNumber && hasSpecial;
    }
    
    // Method to check cell phone number format
    public boolean checkCellPhoneNumber(String cellPhoneNumber) {
        // Using a regular expression to validate South African cell phone numbers
        // Pattern: starts with +27 followed by 9 digits
        // This regex was created with assistance from ChatGPT (OpenAI, 2023)
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, cellPhoneNumber);
    }
    
    // Method to register a user
    public String registerUser(String username, String password, String cellPhoneNumber, String firstName, String lastName) {
        boolean validUsername = checkUserName(username);
        boolean validPassword = checkPasswordComplexity(password);
        boolean validCellPhone = checkCellPhoneNumber(cellPhoneNumber);
        
        if (!validUsername) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        if (!validPassword) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (!validCellPhone) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        // Store user information
        User newUser = new User(username, password, cellPhoneNumber, firstName, lastName);
        registeredUsers.put(username, newUser);
        
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.\nUser registered successfully.";
    }
    
    // Method to login a user
    public boolean loginUser(String username, String password) {
        if (registeredUsers.containsKey(username)) {
            User user = registeredUsers.get(username);
            return user.password.equals(password);
        }
        return false;
    }
    
    // Method to return login status message
    public String returnLoginStatus(String username, String password) {
        boolean loginSuccess = loginUser(username, password);
        
        if (loginSuccess) {
            User user = registeredUsers.get(username);
           return "Welcome " + user.firstName + ", " + user.lastName + " it is great to see you again.";
// Add space after comma ^
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
// TODO code application logic here
     Login loginSystem = new Login();
        Scanner scanner = new Scanner(System.in);
        
        // Registration process
        System.out.println("=== REGISTRATION ===");
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        System.out.print("Enter cell phone number (e.g., +27831234567): ");
        String cellPhone = scanner.nextLine();
        
        String registrationResult = loginSystem.registerUser(username, password, cellPhone, firstName, lastName);
        System.out.println(registrationResult);
        
        // Login process
        System.out.println("\n=== LOGIN ===");
        System.out.print("Enter username: ");
        String loginUsername = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String loginPassword = scanner.nextLine();
        
        String loginStatus = loginSystem.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginStatus);
        
        scanner.close();
    }
    
}
