/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatapplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

/**

- Message class handles message creation, validation, and storage
- @author Student
- Reference: JSON storage methods generated with assistance from ChatGPT
  */
  public class Message {
  private String messageId;
  private int messageNumber;
  private String recipient;
  private String messageText;
  private String messageHash;
  private String status; // “sent”, “stored”, “disregarded”
  
  private static List<Message> sentMessages = new ArrayList<>();
  private static List<Message> storedMessages = new ArrayList<>();
  private static List<Message> disregardedMessages = new ArrayList<>();
  private static int totalMessages = 0;
  
  // Constructor
  public Message() {
  this.messageId = generateMessageId();
  this.messageNumber = ++totalMessages;
  }
  
  // Parameterized constructor
  public Message(String recipient, String messageText) {
  this();
  this.recipient = recipient;
  this.messageText = messageText;
  this.messageHash = createMessageHash();
  }
  
  /**
  - Generates a random 10-digit message ID
  - @return generated message ID
    */
    private String generateMessageId() {
    Random random = new Random();
    StringBuilder id = new StringBuilder();
    for (int i = 0; i < 10; i++) {
    id.append(random.nextInt(10));
    }
    return id.toString();
    }
  
  /**
  - Checks if message ID is not more than 10 characters
  - @param messageId - message ID to check
  - @return true if valid, false otherwise
    */
    public boolean checkMessageID(String messageId) {
    return messageId != null && messageId.length() <= 10;
    }
  
  /**
  - Checks if recipient cell number is correctly formatted
  - @param cellNumber - cell number to check
  - @return 1 if valid, 0 if invalid
    */
    public int checkRecipientCell(String cellNumber) {
    Pattern pattern = Pattern.compile("^\\+\\d{1,3}\\d{1,10}$");
    return pattern.matcher(cellNumber).matches() && cellNumber.length() <= 13 ? 1 : 0;
    }
  
  /**
  - Creates message hash from message ID and text
  - @return formatted message hash
    */
    public String createMessageHash() {
    if (messageId == null || messageText == null || messageText.trim().isEmpty()) {
    return "";
    }
    
    String[] words = messageText.trim().split("\s+");
    String firstWord = words[0].toUpperCase();
    String lastWord = words[words.length - 1].toUpperCase();
    
    String firstTwoDigits = messageId.substring(0, 2);
    
    return firstTwoDigits + ":" + messageNumber + ":" + firstWord + lastWord;
    }
  
  /**
  - Validates message length
  - @param message - message to validate
  - @return validation message
    */
    public String validateMessage(String message) {
    if (message.length() > 250) {
    int excess = message.length() - 250;
    return "Message exceeds 250 characters by “ + excess + “, please reduce size.";
    }
    return "Message ready to send.";
    }
  
  /**
  - Handles message sending based on user choice
  - @param choice - user’s choice (1=send, 2=disregard, 3=store)
  - @return status message
    */
    public String sentMessage(int choice) {
    switch (choice) {
    case 1:
    this.status = "sent";
    sentMessages.add(this);
    return "Message successfully sent.";
    case 2:
    this.status = "disregarded";
    disregardedMessages.add(this);
    return "Press 0 to delete message.";
    case 3:
    this.status = "stored";
    storedMessages.add(this);
    storeMessage();
    return "Message successfully stored.";
    default:
    return "Invalid choice.";
    }
    }
  
  /**
  - Stores message in JSON file
  - Reference: JSON storage implementation assisted by ChatGPT
    */
    public void storeMessage() {
    try {
    Gson gson = new Gson();
    String json = gson.toJson(storedMessages);
    FileWriter writer = new FileWriter("stored_messages.json");
    writer.write(json);
    writer.close();
    } catch (IOException e) {
    System.err.println("Error storing message: "+ e.getMessage());
    }
    }
  
  /**
  - Loads stored messages from JSON file
  - Reference: JSON loading implementation assisted by ChatGPT
  - @return list of stored messages
    */
    public static List<Message> loadStoredMessages() {
    try {
    String content = new String(Files.readAllBytes(Paths.get("stored_messages.json")));
    Gson gson = new Gson();
    Type listType = new TypeToken<List<Message>>(){}.getType();
    return gson.fromJson(content, listType);
    } catch (IOException e) {
    return new ArrayList<>();
    }
    }
  
  /**
  - Returns formatted string of all sent messages
  - @return formatted message list
    */
    public String printMessages() {
    StringBuilder sb = new StringBuilder();
    for (Message msg : sentMessages) {
    sb.append("Message ID: ").append(msg.messageId)
    .append(", Hash: ").append(msg.messageHash)
    .append(", Recipient: ").append(msg.recipient)
    .append(", Message: ").append(msg.messageText)
    .append("\n");
    }
    return sb.toString();
    }
  
  /**
  - Returns total number of messages sent
  - @return total message count
    */
    public int returnTotalMessages() {
    return sentMessages.size();
    }
  
  /**
  - Finds longest message from sent messages
  - @return longest message text
    */
    public String findLongestMessage() {
    String longest = "";
    for (Message msg : sentMessages) {
    if (msg.messageText.length() > longest.length()) {
    longest = msg.messageText;
    }
    }
    return longest;
    }
  
  /**
  - Searches for message by ID
  - @param messageId - ID to search for
  - @return message text if found, empty string otherwise
    */
    public String searchMessageById(String messageId) {
    for (Message msg : sentMessages) {
    if (msg.messageId.equals(messageId)) {
    return msg.messageText;
    }
    }
    return "";
    }
  
  /**
  - Searches for all messages sent to a specific recipient
  - @param recipient - recipient to search for
  - @return list of messages
    */
    public List<String> searchMessagesByRecipient(String recipient) {
    List<String> messages = new ArrayList<>();
    for (Message msg : sentMessages) {
    if (msg.recipient.equals(recipient)) {
    messages.add(msg.messageText);
    }
    }
    // Also check stored messages
    for (Message msg : storedMessages) {
    if (msg.recipient.equals(recipient)) {
    messages.add(msg.messageText);
    }
    }
    return messages;
    }
  
  /**
  - Deletes message by hash
  - @param hash - message hash to delete
  - @return deletion status message
    */
    public String deleteMessageByHash(String hash) {
    for (int i = 0; i < sentMessages.size(); i++) {
    if (sentMessages.get(i).messageHash.equals(hash)) {
    String deletedMessage = sentMessages.get(i).messageText;
    sentMessages.remove(i);
    return "Message " + deletedMessage + " successfully deleted.";
    }
    }
    return "Message not found.";
    }
  
  /**
  - Generates a report of all sent messages
  - @return formatted report
    */
    public String generateReport() {
    StringBuilder report = new StringBuilder();
    report.append("=== MESSAGE REPORT ===\n");
    for (Message msg : sentMessages) {
    report.append("Message Hash: ").append(msg.messageHash).append("\n");
    report.append("Recipient: ").append(msg.recipient).append("\n");
    report.append("Message: ").append(msg.messageText).append("\n");
    report.append("—\n");
    }
    return report.toString();
    }
  
  // Getters and setters
  public String getMessageId() { return messageId; }
  public String getRecipient() { return recipient; }
  public String getMessageText() { return messageText; }
  public String getMessageHash() { return messageHash; }
  public String getStatus() { return status; }
  public int getMessageNumber() { return messageNumber; }
  
  public void setRecipient(String recipient) { this.recipient = recipient; }
  public void setMessageText(String messageText) {
  this.messageText = messageText;
  this.messageHash = createMessageHash();
  }
  
  // Static methods for accessing collections
  public static List<Message> getSentMessages() { return new ArrayList<>(sentMessages); }
  public static List<Message> getStoredMessages() { return new ArrayList<>(storedMessages); }
  public static List<Message> getDisregardedMessages() { return new ArrayList<>(disregardedMessages); }
  
  // Method to populate arrays for testing
  public static void populateTestData() {
  // Clear existing data
  sentMessages.clear();
  storedMessages.clear();
  disregardedMessages.clear();
  totalMessages = 0;
  
  
   // Test data as specified in assignment
   Message msg1 = new Message("+27834557896", "Did you get the cake?");
   msg1.sentMessage(1); // Sent
   
   Message msg2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.");
   msg2.sentMessage(3); // Stored
   
   Message msg3 = new Message("+27834484567", "Yohoooo, I am at your gate.");
   msg3.sentMessage(2); // Disregarded
   
   Message msg4 = new Message("0838884567", "It is dinner time !");
   msg4.sentMessage(1); // Sent
   
   Message msg5 = new Message("+27838884567", "Ok, I am leaving without you.");
   msg5.sentMessage(3); // Stored
  
  
  }
  }