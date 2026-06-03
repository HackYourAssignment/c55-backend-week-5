-- Write here your DDL statements to create the tables for the database.
CREATE TABLE members (
                         member_id SERIAL PRIMARY KEY,
                         email TEXT UNIQUE NOT NULL,
                         name TEXT NOT NULL,
                         phone TEXT,
                         address TEXT
);

CREATE TABLE library_cards (
                        card_id SERIAL PRIMARY KEY,
                        card_number TEXT UNIQUE NOT NULL,
                        issued_on DATE NOT NULL,
                        expires_on DATE NOT NULL CHECK (expires_on > issued_on),
                        member_id INT UNIQUE NOT NULL REFERENCES members(member_id)
);

CREATE TABLE publishers (
                       publisher_id SERIAL PRIMARY KEY,
                       name TEXT UNIQUE NOT NULL
);

CREATE TABLE books (
                       book_id SERIAL PRIMARY KEY,
                       isbn TEXT UNIQUE NOT NULL,
                       title TEXT NOT NULL,
                       publisher_id INT REFERENCES publishers(publisher_id)
);
CREATE TABLE authors (
                        author_id SERIAL PRIMARY KEY,
                        name TEXT UNIQUE NOT NULL
);
CREATE TABLE book_authors (
                        book_id INT NOT NULL REFERENCES books(book_id),
                        author_id INT NOT NULL REFERENCES authors(author_id),
                        PRIMARY KEY (book_id, author_id)
);
CREATE TABLE tags (
                       tag_id SERIAL PRIMARY KEY,
                       name TEXT UNIQUE NOT NULL
);
CREATE TABLE book_tags (
                       book_id INT NOT NULL REFERENCES books(book_id),
                       tag_id INT NOT NULL REFERENCES tags(tag_id),
                       PRIMARY KEY (book_id, tag_id)
);
CREATE TABLE copies (
                        copy_id SERIAL PRIMARY KEY,
                        barcode TEXT UNIQUE NOT NULL,
                        shelf_code TEXT,
                        book_id INT NOT NULL REFERENCES books(book_id)
);

CREATE TABLE borrowings (
                            borrowing_id SERIAL PRIMARY KEY,
                            copy_id INT NOT NULL REFERENCES copies(copy_id),
                            member_id INT NOT NULL REFERENCES members(member_id),
                            borrowed_at TIMESTAMP NOT NULL,
                            due_date TIMESTAMP NOT NULL,
                            returned_at TIMESTAMP,
                            fine_eur NUMERIC DEFAULT 0 CHECK (fine_eur >= 0),
                            CHECK (returned_at IS NULL OR returned_at >= borrowed_at)

);


