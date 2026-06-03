CREATE TABLE members (
	member_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	member_email TEXT NOT NULL UNIQUE,
	member_name TEXT NOT NULL,
	member_phone TEXT NOT NULL,
	member_address TEXT NOT NULL
);

CREATE TABLE library_cards (
	member_id BIGINT PRIMARY KEY REFERENCES members(member_id) ON DELETE CASCADE,
	card_number TEXT NOT NULL UNIQUE,
	card_issued_on DATE NOT NULL,
	card_expires_on DATE NOT NULL,
	CONSTRAINT library_cards_dates_chk CHECK (card_expires_on > card_issued_on)
);

CREATE TABLE publishers (
	publisher_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	publisher_name TEXT NOT NULL UNIQUE
);

CREATE TABLE books (
	book_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	book_isbn TEXT NOT NULL UNIQUE,
	book_title TEXT NOT NULL,
	publisher_id BIGINT NOT NULL REFERENCES publishers(publisher_id) ON DELETE RESTRICT
);

CREATE TABLE authors (
	author_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	author_name TEXT NOT NULL UNIQUE
);

CREATE TABLE book_authors (
	book_id BIGINT NOT NULL REFERENCES books(book_id) ON DELETE CASCADE,
	author_id BIGINT NOT NULL REFERENCES authors(author_id) ON DELETE CASCADE,
	PRIMARY KEY (book_id, author_id)
);

CREATE TABLE tags (
	tag_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	tag_name TEXT NOT NULL UNIQUE
);

CREATE TABLE book_tags (
	book_id BIGINT NOT NULL REFERENCES books(book_id) ON DELETE CASCADE,
	tag_id BIGINT NOT NULL REFERENCES tags(tag_id) ON DELETE CASCADE,
	PRIMARY KEY (book_id, tag_id)
);

CREATE TABLE copies (
	copy_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	copy_barcode TEXT NOT NULL UNIQUE,
	book_id BIGINT NOT NULL REFERENCES books(book_id) ON DELETE RESTRICT,
	shelf_code TEXT NOT NULL
);

CREATE TABLE borrowings (
	borrowing_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	member_id BIGINT NOT NULL REFERENCES members(member_id) ON DELETE RESTRICT,
	copy_id BIGINT NOT NULL REFERENCES copies(copy_id) ON DELETE RESTRICT,
	borrowed_at TIMESTAMP NOT NULL,
	due_date TIMESTAMP NOT NULL,
	returned_at TIMESTAMP NULL,
	fine_eur NUMERIC(10, 2) NOT NULL DEFAULT 0,
	CONSTRAINT borrowings_dates_chk CHECK (due_date > borrowed_at),
	CONSTRAINT borrowings_returned_chk CHECK (returned_at IS NULL OR returned_at >= borrowed_at),
	CONSTRAINT borrowings_fine_chk CHECK (fine_eur >= 0)
);

 