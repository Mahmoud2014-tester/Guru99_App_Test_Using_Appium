## Guru99 App – Mobile Automation Testing (Appium + Java)
This repository contains end-to-end **mobile automation** tests for the Guru99 App using Appium, Java.
It demonstrates best practices in mobile test automation, including clean project structure.

## Project Overview
The purpose of this project is to automate functional test scenarios for the Guru99 mobile application.
Automation is implemented using:

**Appium (UiAutomator2) – Mobile automation tool for Android**

**Java – Programming language used for writing test scripts**

| Component                     | Details                             |
| ----------------------------- | ----------------------------------- |
| **Automation Tool**           | Appium                              |
| **Programming Language**      | Java                                |
| **Build Tool**                | Maven                               |
| **Android Automation Engine** | UiAutomator2                        |
| **IDE**                       | IntelliJ IDEA                       |

```
Guru99_App_Test_Using_Appium/
│
├── src/
│   ├── main/java/
│   │
│   └── test/java/
│       ├── tests/          -> FirstTest.java
│      
│
├── resources/
│   ├── app/                -> Guru99App.apk
│
├── pom.xml                 -> Maven dependencies
├── README.md               -> Documentation

```

## Environment Setup
 **1. Install Requirements**
* Install JDK 8+
* Install Android Studio + SDK + Emulator
* Install Node.js

## Device Capabilities
**UiAutomator2Options configuration:**

```
UiAutomator2Options options = new UiAutomator2Options();
options.setDeviceName("Saber");
options.setPlatformName("Android");
options.setApp("path/to/Guru99.apk");
options.setAutomationName("UiAutomator2");

```

## Implemented Test Scenarios:
```
✔ Launch Guru99 App
✔ Validate login functionality
✔ Navigate to the Home Page
✔ Click on the Input and Fill it
✔ Click the show word button
✔ Check the word that showed in the App
✔ Close the App
```




