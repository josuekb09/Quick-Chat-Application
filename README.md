# Quick Chat Application

A messaging application written in Java. Users create an account with a username, name, password and cellphone number, then log in with the same credentials to send messages.

Built to practise Java programming, user authentication, input validation and data handling.

## Structure

- `quickchatapplication/` - application source code (login, messaging and main entry point)
- `MessageTest.java` - unit tests for the messaging logic

## Running

The Java sources declare the package `com.mycompany.quickchatapplication`. Set up a Java project in an IDE using that package and add the source files from `quickchatapplication/`.

The messaging code uses Gson for JSON storage, and `MessageTest.java` uses JUnit 5. Add these dependencies when configuring the project. This repository does not include a build configuration; compilation and tests have not been verified from a clean checkout.

## Scope

This is a learning project, not a production messaging service. Review credential handling and data storage before adapting it for real users.
