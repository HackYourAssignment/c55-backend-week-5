📘 Task 1 — Library Database (3NF Normalization)
This folder contains all files required to set up and run the database for Task 1, including the schema, seed data, ER diagram, and Docker Compose configuration.

📌 1. ER Diagram
The ER diagram is included in the repository: library_er_diagram.png
It shows all tables and relationships in the normalized database.

📌 2. Running PostgreSQL (Docker)
A docker-compose.yml file is included to start PostgreSQL quickly.
Start the database:

```bash
docker compose up -d
```

Check that the container is running:

```bash
docker ps
```

Connection details:
- Host: localhost
- Port: 5432
- Database: library
- User: postgres
- Password: postgres

📌 3. Apply the Schema
Run the schema file to create all tables and constraints:

```bash
psql -h localhost -p 5432 -U postgres -d library -f schema.sql
```

📌 4. Insert Seed Data
Load the initial dataset:

```bash
psql -h localhost -p 5432 -U postgres -d library -f seed.sql
```

This inserts:
- members
- cards
- publishers
- authors
- tags
- books
- shelves
- copies
- borrows
Sequences are synchronized using setval.

📌 5. Tables Included
- members
- cards
- publishers
- authors
- tags
- books
- shelves
- copies
- borrows
- book_authors (N:M)
- book_tags (N:M)

📌 6. Relationship Types
1:1 — members ↔ cards
1:N — publishers → books
1:N — books → copies
1:N — members → borrows
N:M — books ↔ authors
N:M — books ↔ tags

📌 7. Constraints
PRIMARY KEY on every table
FOREIGN KEY relationships
UNIQUE constraints (email, ISBN, barcode, tag name, etc.)
CHECK constraints (fine ≥ 0, valid dates, etc.)

📌 8. Notes
The schema and seed data are ready to be used in Task 2 (Java JDBC).
The ER diagram reflects the final normalized structure.
The database can be recreated at any time using the steps above.