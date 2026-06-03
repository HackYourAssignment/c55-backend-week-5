CREATE TABLE cards
(
    card_id SERIAL PRIMARY KEY,
    card_number TEXT UNIQUE NOT NULL,
    card_issued_on DATE NOT NULL,
    card_expires_on DATE NOT NULL
);

CREATE TABLE members
(
    member_id SERIAL PRIMARY KEY,
    card_id INT UNIQUE,
    member_email TEXT UNIQUE NOT NULL,
    member_name TEXT NOT NULL,
    member_phone TEXT NOT NULL,
    member_address TEXT NOT NULL,
    FOREIGN KEY (card_id) REFERENCES cards (card_id) ON DELETE CASCADE
);

CREATE TABLE publishers
(
    publisher_id SERIAL PRIMARY KEY,
    publisher_name TEXT UNIQUE NOT NULL
);

CREATE TABLE authors
(
    author_id SERIAL PRIMARY KEY,
    author_name TEXT UNIQUE NOT NULL
);

CREATE TABLE tags
(
    tag_id SERIAL PRIMARY KEY,
    tag_name TEXT UNIQUE NOT NULL
);

CREATE TABLE books
(
    book_id SERIAL PRIMARY KEY,
    book_isbn VARCHAR(13) UNIQUE NOT NULL,
    book_title TEXT NOT NULL,
    publisher_id INT NOT NULL,
    FOREIGN KEY (publisher_id) REFERENCES publishers (publisher_id)
);

CREATE TABLE book_authors
(
    book_id INT NOT NULL,
    author_id INT NOT NULL,
    PRIMARY KEY (book_id, author_id),
    FOREIGN KEY (book_id) REFERENCES books (book_id) ON DELETE CASCADE,
    FOREIGN KEY (author_id) REFERENCES authors (author_id) ON DELETE CASCADE
);

CREATE TABLE book_tags
(
    book_id INT NOT NULL,
    tag_id INT NOT NULL,
    PRIMARY KEY (book_id, tag_id),
    FOREIGN KEY (book_id) REFERENCES books (book_id) ON DELETE CASCADE,
    FOREIGN KEY (tag_id) REFERENCES tags (tag_id) ON DELETE CASCADE
);

CREATE TABLE shelves
(
    shelf_id SERIAL PRIMARY KEY,
    shelf_code TEXT UNIQUE NOT NULL
);

CREATE TABLE copies
(
    copy_id SERIAL PRIMARY KEY,
    copy_barcode TEXT UNIQUE NOT NULL,
    book_id INT NOT NULL,
    shelf_id INT,
    FOREIGN KEY (book_id) REFERENCES books (book_id) ON DELETE CASCADE,
    FOREIGN KEY (shelf_id) REFERENCES shelves (shelf_id)
);

CREATE TABLE borrows
(
    borrow_id SERIAL PRIMARY KEY,
    member_id INT NOT NULL,
    copy_id INT NOT NULL,
    borrowed_at TIMESTAMP NOT NULL,
    due_date TIMESTAMP NOT NULL,
    returned_at TIMESTAMP,
    fine_eur NUMERIC(8,2) NOT NULL DEFAULT 0.00,
    FOREIGN KEY (member_id) REFERENCES members (member_id),
    FOREIGN KEY (copy_id) REFERENCES copies (copy_id)
);