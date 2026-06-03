package org.hyf;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class Main {

    private static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/test";
        String user = "hyfuser";
        String pass = "hyfpassword";
        return DriverManager.getConnection(url, user, pass);
    }

    public static void insertData() {
        try (Connection conn = getConnection()) {

            // 1. Publishers
            PreparedStatement pub = conn.prepareStatement(
                    "INSERT INTO publishers (publisher_name) VALUES (?)"
            );
            pub.setString(1, "O'Reilly");
            pub.executeUpdate();
            pub.setString(1, "Addison-Wesley");
            pub.executeUpdate();

            // 2. Authors
            PreparedStatement auth = conn.prepareStatement(
                    "INSERT INTO authors (author_name) VALUES (?)"
            );
            auth.setString(1, "Douglas Crockford");
            auth.executeUpdate();
            auth.setString(1, "Eric Freeman");
            auth.executeUpdate();

            // 3. Books
            PreparedStatement book = conn.prepareStatement(
                    "INSERT INTO books (book_isbn, book_title, publisher_id) VALUES (?, ?, ?)"
            );
            book.setString(1, "9780596517748");
            book.setString(2, "JavaScript: The Good Parts");
            book.setInt(3, 1);
            book.executeUpdate();

            book.setString(1, "9780596007126");
            book.setString(2, "Head First Design Patterns");
            book.setInt(3, 1);
            book.executeUpdate();

            // 4. Cards
            PreparedStatement card = conn.prepareStatement(
                    "INSERT INTO cards (card_number, card_issued_on, card_expires_on) VALUES (?, ?, ?)"
            );
            card.setString(1, "C-1008");
            card.setDate(2, java.sql.Date.valueOf("2024-01-30"));
            card.setDate(3, java.sql.Date.valueOf("2027-01-30"));
            card.executeUpdate();

            card.setString(1, "C-1004");
            card.setDate(2, java.sql.Date.valueOf("2023-11-20"));
            card.setDate(3, java.sql.Date.valueOf("2026-11-20"));
            card.executeUpdate();

            // 5. Members
            PreparedStatement mem = conn.prepareStatement(
                    "INSERT INTO members (card_id, member_email, member_name, member_phone, member_address) VALUES (?, ?, ?, ?, ?)"
            );
            mem.setInt(1, 1);
            mem.setString(2, "omar@example.com");
            mem.setString(3, "Omar");
            mem.setString(4, "+31689012345");
            mem.setString(5, "Rijnkade 19, Utrecht");
            mem.executeUpdate();

            mem.setInt(1, 2);
            mem.setString(2, "tom@example.com");
            mem.setString(3, "Tom");
            mem.setString(4, "+31645678901");
            mem.setString(5, "Biltstraat 88, Utrecht");
            mem.executeUpdate();

            // 6. Shelves
            PreparedStatement shelf = conn.prepareStatement(
                    "INSERT INTO shelves (shelf_code) VALUES (?)"
            );
            shelf.setString(1, "B-03");
            shelf.executeUpdate();

            // 7. Copies
            PreparedStatement copy = conn.prepareStatement(
                    "INSERT INTO copies (copy_barcode, book_id, shelf_id) VALUES (?, ?, ?)"
            );
            copy.setString(1, "BC-0011");
            copy.setInt(2, 1);
            copy.setInt(3, 1);
            copy.executeUpdate();

            copy.setString(1, "BC-0013");
            copy.setInt(2, 1);
            copy.setInt(3, 1);
            copy.executeUpdate();

            // 8. Borrows
            PreparedStatement bor = conn.prepareStatement(
                    "INSERT INTO borrows (member_id, copy_id, borrowed_at, due_date, returned_at, fine_eur) VALUES (?, ?, ?, ?, ?, ?)"
            );
            bor.setInt(1, 1);
            bor.setInt(2, 1);
            bor.setTimestamp(3, java.sql.Timestamp.valueOf("2025-12-02 08:08:00"));
            bor.setTimestamp(4, java.sql.Timestamp.valueOf("2025-12-23 08:08:00"));
            bor.setTimestamp(5, java.sql.Timestamp.valueOf("2025-12-13 08:08:00"));
            bor.setBigDecimal(6, new java.math.BigDecimal("0.00"));
            bor.executeUpdate();

            bor.setInt(1, 2);
            bor.setInt(2, 2);
            bor.setTimestamp(3, java.sql.Timestamp.valueOf("2026-01-10 08:51:00"));
            bor.setTimestamp(4, java.sql.Timestamp.valueOf("2026-01-31 08:51:00"));
            bor.setTimestamp(5, java.sql.Timestamp.valueOf("2026-01-25 08:51:00"));
            bor.setBigDecimal(6, new java.math.BigDecimal("0.00"));
            bor.executeUpdate();

            System.out.println("Inserted data successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void fetchData() {
        String sql = """
         SELECT 
           b.book_title,
           p.publisher_name,
           c.copy_barcode,
           m.member_name,
           br.borrowed_at,
           br.returned_at
         FROM borrows br
         JOIN copies c ON br.copy_id = c.copy_id
         JOIN books b ON c.book_id = b.book_id
         JOIN publishers p ON b.publisher_id = p.publisher_id
         JOIN members m ON br.member_id = m.member_id
         ORDER BY br.borrowed_at
         LIMIT 10
         """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("- Borrows -");

            while (rs.next()) {
                String row = rs.getString("member_name") + " -> " +
                        rs.getString("book_title") + " (" +
                        rs.getString("copy_barcode") + ")";

                System.out.println(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        insertData();
        fetchData();
    }
}