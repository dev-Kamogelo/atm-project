# ATM Project

A bank ATM system built with Java backend logic and TypeScript display.
Java decides deposit and withdraw rules. TypeScript will only show the screen.

## Current Status

Phase 1 in progress. Java terminal version.

## Features Done

- Deposit flow in Java terminal
- Balance starts at R1000
- Reject deposit amount that is zero or negative
- Reject deposit below R50 minimum
- Print updated balance after successful deposit
- Withdraw flow with insufficient funds check
- Menu for deposit, withdraw, and balance
- PIN check

## Planned

- TypeScript ATM screen with Vite
- Spring Boot API connection
- Database and transaction history
- Tests and demo screenshots

## Tech Stack

- Java 21
- TypeScript with Vite, planned
- Spring Boot, planned
- SQL database, planned

## How To Run

```bash
cd backend-java
java App.java
```

## Deposit Rules

| Input | Result |
| --- | --- |
| 250 | Success, balance becomes R1250 |
| 50 | Success, balance becomes R1050 |
| 49 | Rejected, below R50 minimum |
| 0 | Rejected, invalid amount |
| -50 | Rejected, invalid amount |

## Roadmap

- [x] Project setup and GitHub repo
- [x] Deposit logic
- [x] Withdraw logic
- [x] Menu
- [ ] TypeScript screen
- [ ] API connection
- [ ] Database and history
- [x] PIN and tests