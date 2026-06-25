# Simple Tic-Tac-Toe Game with Java Swing, Login, Statistics, and Database

## Student Information

Name: NADIA DWI RAMADANI
Student ID: 5026251196
Class: E

## Project Description

This project is a simple Tic-Tac-Toe game application developed using Java Swing. The application provides a graphical user interface for login, main menu navigation, playing the game, displaying personal statistics, and showing the Top 5 scorers.
The project uses a one-table MySQL database named `game_project`. The table `players` stores login data and player statistics, including wins, losses, draws, and score.

## Features

* Login using username and password from the database.
* Validate empty username and password input.
* Display Main Menu after successful login.
* Play Tic-Tac-Toe using Java Swing GUI.
* Prevent players from selecting an occupied cell.
* Detect win, lose, and draw results.
* Update player statistics after each completed game.
* Display personal statistics from the database.
* Display total games and win rate.
* Display Top 5 scorers using JTable.
* Provide safe exit confirmation.
* Provide a play again option after the game ends.

## Database

Database Management System: MySQL
Database Name: `game_project`
Table Name: `players`

The `players` table contains:

* `id`
* `username`
* `password`
* `wins`
* `losses`
* `draws`
* `score`

This project uses only one database table, as required by the project guideline.

## How to Create the Database

1. Open XAMPP Control Panel.
2. Start MySQL.
3. Open phpMyAdmin.
4. Create a new database named `game_project`.
5. Open the SQL tab or use the import feature.
6. Run the SQL script from:
database/schema.sql


The SQL file creates the `players` table and inserts sample player accounts.

## Test Accounts

The application provides sample accounts:

Username: student1
Password: 12345

Username: student2
Password: 12345

Username: student3
Password: 12345

Username: student4
Password: 12345

Username: student5
Password: 12345

Username: student6
Password: 12345

Username: student7
Password: 12345

Username: student8
Password: 12345

Username: student9
Password: 12345

Username: student10
Password: 12345

## How to Run the Program

1. Open the project using Apache NetBeans.
2. Make sure MySQL is running in XAMPP.
3. Make sure the database `game_project` and table `players` already exist.
4. Add MySQL Connector/J to the project library.
5. Check the database configuration in `DatabaseManager.java`.
6. Run `Main.java`.

## Class Explanation

### Main.java

Starts the application and opens the Login Window.

### DatabaseManager.java

Handles the JDBC connection between the Java application and the MySQL database.

### Player.java

Stores player data, including id, username, wins, losses, draws, and score.

### PlayerService.java

Handles database operations such as login checking, retrieving player data, updating statistics, and retrieving Top 5 scorers.

### GameLogic.java

Handles the Tic-Tac-Toe game rules, including move validation, winner checking, draw checking, and computer moves.

### LoginFrame.java

Displays the login window and checks username and password through `PlayerService`.

### MainMenuFrame.java

Displays the main menu after successful login and provides navigation to Start Game, My Statistics, Top 5 Scorers, and Exit.

### GameFrame.java

Displays the Tic-Tac-Toe board using Swing buttons and connects the GUI with `GameLogic`.

### StatisticsFrame.java

Displays the logged-in player's personal statistics from the database, including total score, wins, losses, draws, total games, and win rate.

### TopScorersFrame.java

Displays the Top 5 scorers from the database using JTable.

## Application Screenshots

### Login Window

![Login Window](screenshots/login-window.png)

### Empty Login Validation

![Empty Login Validation](screenshots/login-empty-window.png)

### Failed Login

![Failed Login](screenshots/login-failed-window.png)

### Successful Login

![Successful Login](screenshots/login-success-window.png)

### Main Menu Window

![Main Menu Window](screenshots/main-menu-window.png)

### Game Window

![Game Window](screenshots/game-window.png)

### Win Result

![Win Result](screenshots/game-win-window.png)

### Lose Result

![Lose Result](screenshots/game-lose-window.png)

### Draw Result

![Draw Result](screenshots/game-draw-window.png)

### Statistics Window

![Statistics Window](screenshots/statistics-window.png)

### Top Score Window

![Top Score Window](screenshots/topscore-window.png)

### Close Confirmation Window

![Close Confirmation Window](screenshots/close-window.png)

## GitHub Repository Link

GitHub: [Isi link GitHub kamu nanti]

## YouTube Demonstration Video Link

YouTube: [Isi link YouTube kamu nanti]

## Conclusion

This project demonstrates the use of Java Swing GUI, simple Object-Oriented Programming, JDBC database connection, game logic implementation, and database-based player statistics in a small complete application.

