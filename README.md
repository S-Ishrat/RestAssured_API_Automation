# API Automation using Rest Assured
## Project Overview
This project focuses on automating key financial operations of the Dmoney API using Rest Assured. It covers end-to-end transaction workflows including user creation, fund transfer, and balance validation. Test execution is managed using TestNG and results are visualized with Allure reports.

## Test Scenarios
- Login by admin (admin@roadtocareer.net/1234)
- Create 2 new customers and a agent
- Give 2000 tk from System account to the newly created agent
- Deposit 1500 tk to a customer from the agent account
- Withdraw 500 tk by the customer to the agent
- Send money 500 tk to another customer
- Payment 100 tk to any merchant by the recipient customer
- Check balance of the recipient customer

## Tech Stack
- **Language:** Java  
- **Automation Tool:** Rest Assured  
- **Build Tool:** Gradle  

## How to Run
1. Clone the project  
2. Open the project in IntelliJ IDEA  
3. Open the terminal  
4. Run the following command:
```bash
gradle clean test
