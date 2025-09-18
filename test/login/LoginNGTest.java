/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package login;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class LoginNGTest {
   

    private Login loginSystem;

    @BeforeMethod
    public void setUp() {
        loginSystem = new Login();
    }

    //Username Tests
    @Test
    public void testValidUsername() {
        Assert.assertTrue(loginSystem.checkUserName("usr_"),
                "Expected username with underscore and <= 5 chars to be valid.");
    }

    @Test
    public void testInvalidUsername_NoUnderscore() {
        Assert.assertFalse(loginSystem.checkUserName("user"),
                "Expected username without underscore to be invalid.");
    }

    @Test
    public void testInvalidUsername_TooLong() {
        Assert.assertFalse(loginSystem.checkUserName("long_6"),
                "Expected username longer than 5 chars to be invalid.");
    }

    //Password Tests
    @Test
    public void testValidPassword() {
        Assert.assertTrue(loginSystem.checkPasswordComplexity("Strong@123"),
                "Expected valid password to pass complexity check.");
    }

    @Test
    public void testInvalidPassword_NoCapital() {
        Assert.assertFalse(loginSystem.checkPasswordComplexity("weak@123"),
                "Expected password without capital letter to fail.");
    }

    @Test
    public void testInvalidPassword_NoNumber() {
        Assert.assertFalse(loginSystem.checkPasswordComplexity("Weak@pass"),
                "Expected password without number to fail.");
    }

    @Test
    public void testInvalidPassword_NoSpecialChar() {
        Assert.assertFalse(loginSystem.checkPasswordComplexity("Weak1234"),
                "Expected password without special char to fail.");
    }

    @Test
    public void testInvalidPassword_TooShort() {
        Assert.assertFalse(loginSystem.checkPasswordComplexity("S@1a"),
                "Expected password shorter than 8 chars to fail.");
    }

    //Cell Phone Tests
    @Test
    public void testValidCellPhone() {
        Assert.assertTrue(loginSystem.checkCellPhoneNumber("+27831234567"),
                "Expected valid SA cell phone number to pass.");
    }

    @Test
    public void testInvalidCellPhone_MissingPlus() {
        Assert.assertFalse(loginSystem.checkCellPhoneNumber("27831234567"),
                "Expected cell phone without '+' to fail.");
    }

    @Test
    public void testInvalidCellPhone_TooShort() {
        Assert.assertFalse(loginSystem.checkCellPhoneNumber("+2783"),
                "Expected too short cell phone number to fail.");
    }

    //Registration Tests
    @Test
    public void testSuccessfulRegistration() {
        String result = loginSystem.registerUser("usr_", "Strong@123", "+27831234567", "John", "Doe");
        Assert.assertTrue(result.contains("User registered successfully"),
                "Expected successful registration message.");
    }

    @Test
    public void testRegistrationFails_BadUsername() {
        String result = loginSystem.registerUser("baduser", "Strong@123", "+27831234567", "John", "Doe");
        Assert.assertTrue(result.contains("Username is not correctly formatted"),
                "Expected registration to fail due to bad username.");
    }

    @Test
    public void testRegistrationFails_BadPassword() {
        String result = loginSystem.registerUser("usr_", "weakpass", "+27831234567", "John", "Doe");
        Assert.assertTrue(result.contains("Password is not correctly formatted"),
                "Expected registration to fail due to weak password.");
    }

    @Test
    public void testRegistrationFails_BadCellPhone() {
        String result = loginSystem.registerUser("usr_", "Strong@123", "0831234567", "John", "Doe");
        Assert.assertTrue(result.contains("Cell phone number incorrectly formatted"),
                "Expected registration to fail due to invalid cell phone.");
    }

    //Login Tests 
    @Test
    public void testLoginSuccess() {
        loginSystem.registerUser("usr_", "Strong@123", "+27831234567", "John", "Doe");
        String status = loginSystem.returnLoginStatus("usr_", "Strong@123");
        Assert.assertTrue(status.contains("Welcome John, Doe"),
                "Expected successful login welcome message.");
    }

    @Test
    public void testLoginFails_WrongPassword() {
        loginSystem.registerUser("usr_", "Strong@123", "+27831234567", "John", "Doe");
        String status = loginSystem.returnLoginStatus("usr_", "WrongPass!");
        Assert.assertTrue(status.contains("Username or password incorrect"),
                "Expected login to fail with wrong password.");
    }

    @Test
    public void testLoginFails_UserNotRegistered() {
        String status = loginSystem.returnLoginStatus("ghost_", "Ghost@123");
        Assert.assertTrue(status.contains("Username or password incorrect"),
                "Expected login to fail for unregistered user.");
    }
}

