# Word Game - Backend

A multiplayer word guessing game built with Java and Spring Boot.

## How it works
- Player 1 creates a game and sets a secret word
- Player 2 joins using a room code and tries to guess the word
- The game tracks attempts and announces the winner

## Tech Stack
- Java 25
- Spring Boot 4.0.6
- PostgreSQL
- Spring Data JPA
- Lombok

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/game/create?secretWord={word} | Create a new game |
| POST | /api/game/{roomCode}/join | Join an existing game |
| POST | /api/game/{roomCode}/guess?guess={word} | Make a guess |
| GET | /api/game/{roomCode} | Get game status |

## How to run locally
1. Install PostgreSQL and create a database called `wordgame`
2. Update `application.properties` with your database credentials
3. Run `./mvnw spring-boot:run`
4. Backend runs on `http://localhost:8080`