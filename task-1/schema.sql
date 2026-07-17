-- Write here your DDL statements to create the tables for the database.


CREATE TABLE IF NOT EXISTS cards
(
    card_id SERIAL PRIMARY KEY,
    card_number TEXT UNIQUE NOT NULL,
    card_issued_on DATE NOT NULL,
    card_expires_on DATE NOT NULL,
    CHECK (card_expires_on > card_issued_on)
);


CREATE TABLE IF NOT EXISTS members
(
    member_id      SERIAL PRIMARY KEY,
    card_id        INTEGER UNIQUE,
    member_email   TEXT UNIQUE NOT NULL,
    member_name    TEXT        NOT NULL,
    member_phone   TEXT     NOT NULL,
    member_address TEXT        NOT NULL,
    CONSTRAINT fk_card_id
        FOREIGN KEY (card_id)
            REFERENCES cards (card_id) ON DELETE SET NULL
);


CREATE TABLE IF NOT EXISTS publishers
(
    publisher_id SERIAL PRIMARY KEY,
    publisher_name TEXT UNIQUE NOT NULL
);


CREATE TABLE IF NOT EXISTS authors
(
    author_id SERIAL PRIMARY KEY,
    author_name TEXT NOT NULL
);


CREATE TABLE IF NOT EXISTS tags
(
    tag_id SERIAL PRIMARY KEY,
    tag_name VARCHAR(25) UNIQUE NOT NULL
);


CREATE TABLE IF NOT EXISTS books
(
    book_id SERIAL PRIMARY KEY,
    book_isbn VARCHAR(13) UNIQUE NOT NULL,
    book_title TEXT NOT NULL,
    publisher_id INTEGER NOT NULL,
    CONSTRAINT fk_publisher_id
        FOREIGN KEY(publisher_id)
             REFERENCES publishers (publisher_id)
);


CREATE TABLE IF NOT EXISTS book_authors
(
    book_id INTEGER NOT NULL,
    author_id INTEGER NOT NULL,
    PRIMARY KEY (book_id, author_id),
    FOREIGN KEY(book_id) REFERENCES books (book_id) ON DELETE CASCADE,
    FOREIGN KEY(author_id) REFERENCES authors(author_id) ON DELETE CASCADE

);

CREATE TABLE IF NOT EXISTS book_tags
(
    book_id INTEGER NOT NULL,
    tag_id INTEGER NOT NULL,
    PRIMARY KEY (book_id, tag_id),
    FOREIGN KEY(book_id) REFERENCES books(book_id) ON DELETE CASCADE,
    FOREIGN KEY(tag_id) REFERENCES tags(tag_id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS shelves
(
    shelf_id SERIAL PRIMARY KEY,
    shelf_code TEXT UNIQUE NOT NULL
);


CREATE TABLE IF NOT EXISTS copies
(
    copy_id SERIAL PRIMARY KEY,
    copy_barcode TEXT UNIQUE NOT NULL,
    book_id INTEGER NOT NULL,
    shelf_id INTEGER,
    CONSTRAINT fk_book_id
        FOREIGN KEY (book_id)
            REFERENCES books(book_id) ON DELETE CASCADE,
    CONSTRAINT fk_shelf_id
        FOREIGN KEY (shelf_id)
            REFERENCES shelves(shelf_id)
);

CREATE TABLE IF NOT EXISTS borrows
(
    borrow_id SERIAL PRIMARY KEY,
    member_id INTEGER NOT NULL,
    copy_id INTEGER NOT NULL,
    borrowed_at TIMESTAMP NOT NULL,
    due_date TIMESTAMP NOT NULL,
    returned_at TIMESTAMP,
    fine_eur NUMERIC(8,2) NOT NULL DEFAULT 0.00,

    CHECK (due_date >= borrowed_at ),
    CHECK (returned_at IS NULL OR returned_at >= borrowed_at),
    CHECK (fine_eur >= 0.00),
    CONSTRAINT fk_member_id
        FOREIGN KEY (member_id)
            REFERENCES members(member_id),
    CONSTRAINT fk_copy_id
        FOREIGN KEY (copy_id)
            REFERENCES copies(copy_id)
);

