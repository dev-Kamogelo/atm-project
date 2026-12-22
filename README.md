# ATM Project

A bank ATM system built with Java backend logic and a planned TypeScript display.
Java decides deposit and withdraw rules. TypeScript will only show the screen.

## Current Status

Phase 1 in progress. Java terminal version.

## Features Done

- Balance starts at R1000
- PIN authentication with 3-attempt lockout
- Interactive menu for deposit, withdraw, check balance, and exit
- Deposit flow in Java terminal
  - Rejects zero or negative amounts
  - Rejects amounts below R50 minimum
  - Prints updated balance after a successful deposit
- Withdraw flow in Java terminal
  - Rejects zero or negative amounts
  - Rejects amounts below R50 minimum
  - Rejects amounts that exceed the current balance
  - Prints updated balance after a successful withdrawal

## Planned

- Safe input handling for non-numeric entries
- Unit tests for deposit and withdraw rules
- TypeScript ATM screen with Vite
- Spring Boot API connection
- SQL database and transaction history
- Demo screenshots

## Tech Stack

- Java 21
- TypeScript with Vite (planned)
- Spring Boot (planned)
- SQL database (planned)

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

## Withdraw Rules

*(Assuming starting balance of R1000)*

| Input | Result |
| --- | --- |
| 200 | Success, balance becomes R800 |
| 50 | Success, balance becomes R950 |
| 1200 | Rejected, exceeds current balance |
| 49 | Rejected, below R50 minimum |
| 0 | Rejected, invalid amount |
| -50 | Rejected, invalid amount |

## Roadmap

- [x] Project setup and GitHub repo
- [x] PIN check (3-attempt lockout)
- [x] Deposit logic
- [x] Withdraw logic
- [x] Menu
- [ ] Unit tests
- [ ] TypeScript screen
- [ ] API connection
- [ ] Database and transaction history