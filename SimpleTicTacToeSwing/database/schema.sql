CREATE DATABASE IF NOT EXISTS game_project;

USE game_project;

DROP TABLE IF EXISTS players;

CREATE TABLE players (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    wins INT DEFAULT 0,
    losses INT DEFAULT 0,
    draws INT DEFAULT 0,
    score INT DEFAULT 0
);

INSERT INTO players (username, password, wins, losses, draws, score)
VALUES
('student1', '12345', 0, 0, 0, 0),
('student2', '12345', 0, 0, 0, 0),
('student3', '12345', 0, 0, 0, 0),
('student4', '12345', 0, 0, 0, 0),
('student5', '12345', 0, 0, 0, 0),
('student6', '12345', 0, 0, 0, 0),
('student7', '12345', 0, 0, 0, 0),
('student8', '12345', 0, 0, 0, 0),
('student9', '12345', 0, 0, 0, 0),
('student10', '12345', 0, 0, 0, 0);
