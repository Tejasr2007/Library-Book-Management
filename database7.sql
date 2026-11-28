CREATE DATABASE bookstore_db;

USE bookstore_db;

CREATE TABLE books (
    book_id INT PRIMARY KEY,
    book_name VARCHAR(100),
    author VARCHAR(100),
    category VARCHAR(50),
    available_copies INT
);

INSERT INTO books VALUES
(101, 'Java Programming', 'James Gosling', 'Programming', 10),
(102, 'Python Basics', 'Guido van Rossum', 'Programming', 5),
(103, 'Wings of Fire', 'A.P.J. Abdul Kalam', 'Biography', 8),
(104, 'The Alchemist', 'Paulo Coelho', 'Fiction', 0),
(105, 'Database Systems', 'Raghu Ramakrishnan', 'Database', 4);