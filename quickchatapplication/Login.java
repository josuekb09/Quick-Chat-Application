/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatapplication;
import java.util.regex.Pattern;

/**

- Login class handles user registration and authentication
- @author Student
- Reference: AI assistance used for regular expressions - OpenAI. (2024). ChatGPT (GPT-4). Retrieved from https://chat.openai.com
  */
  public class Login {
  private String username;
  private String password;
  private String firstName;
  private String lastName;
  private String cellPhone;
  
  // Constructor
  public Login() {
  this.username = "";
  this.password = "";
  this.firstName = "";
  this.lastName = "";
  this.cellPhone = "";
  }
  
  // Parameterized constructor for testing
  public Login(String username, String password, String firstName, String lastName, String cellPhone) {
  this.username = username;
  this.password = password;
  this.firstName = firstName;
  this.lastName = lastName;
  this.cellPhone = cellPhone;
  }
  
  /**
  - Checks if username contains underscore and is no more than 5 characters
  - @param username - the username to check
  - @return true if valid, false otherwise
    */
    public boolean checkUserName(String username) {
    return username.contains("_") && username.length() <= 5;
    }
  
  /**
  - Checks if password meets complexity requirements
  - @param password - the password to check
  - @return true if valid, false otherwise
    */
    public boolean checkPasswordComplexity(String password) {
    if (password.length() < 8) return false;
    
    boolean hasUpper = false;
    boolean hasNumber = false;
    boolean hasSpecial = false;
    
    for (char c : password.toCharArray()) {
    if (Character.isUpperCase(c)) hasUpper = true;
    if (Character.isDigit(c)) hasNumber = true;
    if (!Character.isLetterOrDigit(c)) hasSpecial = true;
    }
    
    return hasUpper && hasNumber && hasSpecial;
    }
  
  /**
  - Checks if cell phone number is correctly formatted with international code
  - @param cellPhone - the cell phone number to check
  - @return true if valid, false otherwise
  - Reference: Regular expression generated with assistance from ChatGPT
    */
    public boolean checkCellPhoneNumber(String cellPhone) {
    // Pattern for international code (+country code) followed by up to 10 digits
    Pattern pattern = Pattern.compile("^\\+\\d{1,3}\\d{1,10}$");
    return pattern.matcher(cellPhone).matches() && cellPhone.length() <= 13;
    }
  
  /**
  - Registers a new user with validation
  - @param username - username to register
  - @param password - password to register
  - @param firstName - user’s first name
  - @param lastName - user’s last name
  - @param cellPhone - user’s cell phone
  - @return registration status message
    */
    public String registerUser(String username, String password, String firstName, String lastName, String cellPhone) {
    if (!checkUserName(username)) {
    return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
    }
    
    if (!checkPasswordComplexity(password)) {
    return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
    }
    
    if (!checkCellPhoneNumber(cellPhone)) {
    return "Cell phone number incorrectly formatted or does not contain international code.";
    }
    
    // Store user details
    this.username = username;
    this.password = password;
    this.firstName = firstName;
    this.lastName = lastName;
    this.cellPhone = cellPhone;
    
    return "User registered successfully.";
    }
  
  /**
  - Authenticates user login
  - @param username - entered username
  - @param password - entered password
  - @return true if login successful, false otherwise
    */
    public boolean loginUser(String username, String password) {
    return this.username.equals(username) && this.password.equals(password);
    }
  
  /**
  - Returns login status message
  - @param username - entered username
  - @param password - entered password
  - @return login status message
    */
    public String returnLoginStatus(String username, String password) {
    if (loginUser(username, password)) {
    return "Welcome “ + firstName + “ ,” + lastName + “ it is great to see you again.";
    } else {
    return "Username or password incorrect, please try again.";
    }
    }
  
  // Getters for testing purposes
  public String getUsername() { return username; }
  public String getFirstName() { return firstName; }
  public String getLastName() { return lastName; }
  }