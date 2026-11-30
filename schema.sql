CREATE DATABASE IF NOT EXISTS librarydb;
USE librarydb;

CREATE TABLE IF NOT EXISTS users (
    userId INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100),
    password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS books (
    bookId INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    author VARCHAR(150),
    isbn VARCHAR(30),
    category VARCHAR(100),
    quantity INT DEFAULT 0,
    publishedYear INT
);

CREATE TABLE IF NOT EXISTS member_register (
    memberId INT AUTO_INCREMENT PRIMARY KEY,
    fname VARCHAR(50),
    lname VARCHAR(50),
    age INT,
    gender VARCHAR(10),
    email VARCHAR(100),
    phoneNo VARCHAR(20),
    memberType VARCHAR(20),
    department VARCHAR(100),
    regDate DATE,
    address VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS borrow_records (
    borrowId INT AUTO_INCREMENT PRIMARY KEY,
    bookId INT,
    memberId INT,
    borrowDate DATE,
    dueDate DATE,
    returnDate DATE NULL
);

INSERT INTO users (username, email, password)
VALUES ('admin', 'admin@example.com', 'admin123');