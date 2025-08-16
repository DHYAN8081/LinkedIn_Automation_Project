# LinkedIn Login Automation Project  

## Project Overview  
The **LinkedIn Login Automation** project demonstrates how to automate the **credential login functionality** of [LinkedIn](https://www.linkedin.com/) using **Selenium WebDriver** with Java and TestNG.  

This project ensures that the login flow is tested thoroughly for **valid credentials**, improving testing efficiency and reliability before deployment.  

---

## Problems Faced During Creation of this Project  
- **Dynamic Web Elements:** LinkedIn frequently updates its UI, which caused locator issues. Solved using **XPath with contains() and dynamic strategies**.  
- **Synchronization Issues:** Login page elements load at different times → resolved using **Explicit Waits** for professional synchronization.  
- **Security Restrictions:** CAPTCHA cannot be automated, hence handled manually. Script pauses after username & password entry, waiting for CAPTCHA to be solved.  

---

## Tech Stack & Tools  
- **Programming Language:** Java  
- **Automation Framework:** Selenium WebDriver with TestNG  
- **Build Tool:** Maven  
- **Locators:** XPath, CSS Selectors  
- **Wait Strategies:** Explicit Wait (WebDriverWait)  
- **Version Control:** Git & GitHub  
- **IDE:** Eclipse / IntelliJ IDEA  

---

## Project Structure 
LinkedIn_Automation
│── src/main/java
│ ├── pages
│ │ └── LoginPage.java # Page Object for LinkedIn login
│ ├── utils
│ │ └── DriverFactory.java # Driver initialization (ChromeDriver)
│
│── src/test/java
│ └── tests
│ └── TestLogin.java # TestNG test cases for login
│
│── pom.xml # Maven dependencies
│── README.md # Project Documentation