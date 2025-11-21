# ATM Interface

A simple, interactive, console-based ATM simulation written in Java and built with Maven. It demonstrates core ATM workflows, clean object modeling, and a small but complete CLI experience.

> Status: Prototype / Educational

## Table of Contents
- [ATM Interface](#atm-interface)
  - [Table of Contents](#table-of-contents)
  - [Overview](#overview)
  - [Features](#features)
  - [Architecture](#architecture)
    - [Class Responsibilities](#class-responsibilities)
    - [Data Flow](#data-flow)
  - [Getting Started](#getting-started)
    - [Prerequisites](#prerequisites)
    - [Installation](#installation)
    - [Build](#build)
    - [Run](#run)
    - [Test](#test)
  - [Usage](#usage)
    - [Demo Credentials](#demo-credentials)
    - [CLI Menu](#cli-menu)
    - [Examples](#examples)
  - [Configuration](#configuration)
  - [Project Structure](#project-structure)
  - [Development](#development)
    - [Code Style](#code-style)
    - [Testing Strategy](#testing-strategy)
    - [Releasing](#releasing)
  - [Troubleshooting](#troubleshooting)
  - [Roadmap](#roadmap)
  - [Security](#security)
  - [Contributing](#contributing)
  - [Links \& References](#links--references)
  - [License](#license)
  - [Last Updated](#last-updated)

## Overview
This project is a minimal ATM interface designed for teaching and demonstration. It shows how to:
- Authenticate users
- Maintain account state and transaction history
- Validate inputs for withdrawals, deposits, and transfers
- Structure a small Java application with clear domain classes

## Features
- User authentication (demo users)
- Transaction history with timestamp and running balance
- Withdraw with amount and balance validation
- Deposit with amount validation
- Transfer with source/recipient validation and dual-sided history entries
- Balance inquiry
- Executable JAR via Maven configuration

## Architecture

### Class Responsibilities
| Class | Responsibility |
|---|---|
| `App` | Entry point, demo data setup, authentication prompt, and main menu loop |
| `ATMOperations` | Orchestrates interactive operations (withdraw, deposit, transfer, history, balance) |
| `Account` | Domain model for balance and transaction list; implements business methods |
| `Transaction` | Immutable transaction record with timestamp, amount, type, and post-balance |
| `User` | Simple user model with `userId`, `pin`, and associated `accountNumber` |

### Data Flow
1. `App` initializes demo `User` and `Account` instances and authenticates input credentials.
2. On success, it creates `ATMOperations` for the current `Account` and shows the main menu.
3. `ATMOperations` reads user actions and invokes `Account` business methods.
4. `Account` updates balance and records `Transaction` entries.
5. Output is printed to the console.

## Getting Started

### Prerequisites
- Java 11+
- Maven 3.6+
- A terminal/console environment

### Installation
```sh
# Verify tools
java -version
mvn -version

# Clone your repository (example)
git clone <your-repo-url> atm-interface
cd atm-interface
```

### Build
```sh
mvn clean package
```

### Run
```sh
java -jar target/atm-interface-1.0-SNAPSHOT.jar
```

### Test
```sh
mvn test
```

## Usage

### Demo Credentials
Use one of the demo users to sign in:
| User ID | PIN  | Account No. | Initial Balance |
|---|---|---|---|
| `user123` | `1234` | `ACC001` | `10000.00` |
| `user456` | `5678` | `ACC002` | `15000.00` |

> Note: The transfer flow currently validates the recipient as `ACC002`. When prompted, enter `ACC002` as the recipient account number.

### CLI Menu
On launch, you will see:
```text
┌─────────────── MAIN MENU ───────────────┐
│ 1. Transaction History                  │
│ 2. Withdraw                             │
│ 3. Deposit                              │
│ 4. Transfer                             │
│ 5. Check Balance                        │
│ 6. Quit                                 │
└─────────────────────────────────────────┘
```

### Examples
- Withdraw
```text
Enter amount to withdraw: ₹500
✓ Withdrawal successful!
Current Balance: ₹9500.0
```

- Deposit
```text
Enter amount to deposit: ₹1000
✓ Deposit successful!
Current Balance: ₹10500.0
```

- Transfer
```text
Enter recipient account number: ACC002
Enter amount to transfer: ₹500
✓ Transfer successful!
Current Balance: ₹10000.0
```

- Java snippet (business logic)
```java
// src/main/java/com/atm/Account.java
Account a = new Account("ACC001", 10000.0);
a.deposit(500);
boolean ok = a.withdraw(200);
if (ok) {
    System.out.println(a.getBalance());
}
```

## Configuration
- Demo users and accounts are created in `App.initializeData()`.
- Main class is `com.atm.App` (configured in `pom.xml` for the executable JAR).
- To change demo data, edit:
  - `src/main/java/com/atm/App.java` → `initializeData()`
- To allow transfers to any valid account, adjust `ATMOperations.performTransfer(...)` to look up recipient by input rather than checking only `ACC002`.

## Project Structure
```
atm-interface/
├─ src/
│  ├─ main/
│  │  └─ java/com/atm/
│  │     ├─ App.java
│  │     ├─ ATMOperations.java
│  │     ├─ Account.java
│  │     ├─ Transaction.java
│  │     └─ User.java
│  └─ test/
│     └─ java/com/atm/AppTest.java
├─ pom.xml
└─ README.md
```

## Development

### Code Style
- Java 11, standard formatting.
- Keep domain logic in `Account`, orchestration and I/O in `ATMOperations`.
- Keep `App` minimal: setup, authentication, menu loop.

### Testing Strategy
- Unit tests with JUnit 4 (`AppTest` scaffold included).
- Suggested coverage:
  - `Account`: deposit/withdraw/transfer validation and state changes
  - `Transaction`: formatting and data integrity

### Releasing
- Package an executable JAR:
```sh
mvn clean package
# outputs: target/atm-interface-1.0-SNAPSHOT.jar
```

## Troubleshooting
- `java` or `mvn` not found: Install JDK and Maven; set `JAVA_HOME`; add to `PATH`.
- JAR missing: Ensure `mvn clean package` succeeded and check `target/`.
- Input errors: Enter numeric amounts where required; follow on-screen prompts.

## Roadmap
- Generalized transfer to any existing account
- PIN retry limits and account lockout
- Externalized configuration and persistent storage
- Internationalization and currency formatting
- Expanded test coverage

## Security
- Demo-only credentials; do not use in production.
- No persistence layer; no encryption.
- Add input sanitization and logging policies before real-world use.

## Contributing
- Fork, create a feature branch, commit with clear messages, and open a pull request.
- Please include tests where applicable.

## Links & References
- Java: https://adoptium.net
- Maven: https://maven.apache.org
- JUnit 4: https://junit.org/junit4/
- Source files:
  - `src/main/java/com/atm/App.java`
  - `src/main/java/com/atm/ATMOperations.java`
  - `src/main/java/com/atm/Account.java`
  - `src/main/java/com/atm/Transaction.java`
  - `src/main/java/com/atm/User.java`

## License
No license specified. If you intend to open-source this project, consider adding a `LICENSE` file (e.g., MIT, Apache-2.0) at the repository root.

## Last Updated
2025-11-21