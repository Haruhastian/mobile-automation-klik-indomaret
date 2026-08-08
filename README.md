# Cucumber Mock Apps Mobile Automation

Mobile UI automation testing project using Java, Maven, Cucumber, Appium, and Android.

## Tech Stack

- Java 11
- Maven
- Cucumber
- Appium
- Selenium
- UiAutomator2
- Android
- JUnit/TestNG

## Test Scope

This project covers mobile automation testing for the Klik Indomaret application.

### Implemented

- Appium Android driver setup
- Application launch configuration
- Cucumber BDD feature
- Page Object Model
- Login test flow
- Test data configuration using properties

### Work in Progress

The login flow is currently under development.

The test is able to:

- Initialize Android device
- Launch the application
- Detect the application package/activity
- Initialize Appium session
- Execute Cucumber scenarios

The current blocker is related to locating/interacting with the login input element.

## Known Issue

The login input element is currently not consistently located by the configured Appium locator.

Example:

`com.indomaret.klikindomaret:id/7i`

Further investigation is required to identify a stable locator from the Android UI hierarchy.

## Prerequisites

- Java 11
- Maven
- Android SDK
- ADB
- Appium Server
- Android device/emulator

## Configuration

Copy:

`application.properties.example`

to:

`application.properties`

Then configure your local device and test credentials.

Do not commit `application.properties` if  contains crucial local configuration and credentials.

## Running Tests

Start Appium Server and make sure the Android device is connected:

Check the devices and run:
```bash
adb devices
mvn clean test
or
mvn clean verify
