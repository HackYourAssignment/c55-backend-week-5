package org.hyf;

import java.math.BigDecimal;
import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/library";
        String user = "postgres";
        String password = "postgres";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to database");

            insertData(connection);
            fetchData(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertData(Connection connection) throws SQLException {
        System.out.println("Inserting demo data...");

        // Insert into  publishers
        String insertPublisher = "INSERT INTO publishers (publisher_name) VALUES (?) RETURNING publisher_id";
        int publisherId1, publisherId2;
        try (PreparedStatement ps = connection.prepareStatement(insertPublisher)) {
            ps.setString(1, "Tech Books Publishing");
            ResultSet rs1 = ps.executeQuery();
            rs1.next();
            publisherId1 = rs1.getInt(1);

            ps.setString(1, "Future Minds Press");
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            publisherId2 = rs2.getInt(1);
        }
        System.out.println("Publishers data inserted");

        // Insert into  authors
        String insertAuthor = "INSERT INTO authors(author_name) VALUES (?) RETURNING author_id";
        int authorId1, authorId2;
        try (PreparedStatement ps = connection.prepareStatement(insertAuthor)) {
            ps.setString(1, "Ada Lovelace");
            ResultSet rs1 = ps.executeQuery();
            rs1.next();
            authorId1 = rs1.getInt(1);

            ps.setString(1, "Niklaus Wirth");
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            authorId2 = rs2.getInt(1);
        }
        System.out.println("Authors data inserted");

        // Insert into  tags
        String insertTag = "INSERT INTO tags(tag_name) VALUES (?) RETURNING tag_id";
        int tagId1, tagId2;
        try (PreparedStatement ps = connection.prepareStatement(insertTag)) {
            ps.setString(1, "computing");
            ResultSet rs1 = ps.executeQuery();
            rs1.next();
            tagId1 = rs1.getInt(1);

            ps.setString(1, "innovation");
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            tagId2 = rs2.getInt(1);
        }
        System.out.println("Tags data inserted");

        // Insert into  shelves
        String insertShelf = "INSERT INTO shelves(shelf_code) VALUES (?) RETURNING shelf_id";
        int shelfId1, shelfId2;
        try (PreparedStatement ps = connection.prepareStatement(insertShelf)) {
            ps.setString(1, "D-02");
            ResultSet rs1 = ps.executeQuery();
            rs1.next();
            shelfId1 = rs1.getInt(1);

            ps.setString(1, "E-01");
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            shelfId2 = rs2.getInt(1);
        }
        System.out.println("Shelves data inserted");

        // Insert into  books
        String insertBook = "INSERT INTO books(book_isbn, book_title, publisher_id) VALUES (?, ?, ?) RETURNING book_id";
        int bookId1, bookId2;
        try (PreparedStatement ps = connection.prepareStatement(insertBook)) {
            ps.setString(1, "The Future of Computing");
            ps.setString(2, "9790137081073");
            ps.setInt(3, publisherId1);
            ResultSet rs1 = ps.executeQuery();
            rs1.next();
            bookId1 = rs1.getInt(1);

            ps.setString(1, "Algorithms Reimagined");
            ps.setString(2, "9790137081094");
            ps.setInt(3, publisherId2);
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            bookId2 = rs2.getInt(1);
        }
        System.out.println("Books data inserted");

        // Insert into cards
        String insertCard = "INSERT INTO cards(card_number, card_issued_on, card_expires_on) VALUES (?, ?, ?) RETURNING card_id";
        int cardId1, cardId2;
        try (PreparedStatement ps = connection.prepareStatement(insertCard)) {
            ps.setString(1, "C-1011");
            ps.setDate(2, Date.valueOf("2026-06-01"));
            ps.setDate(3, Date.valueOf("2029-06-01"));
            ResultSet rs1 = ps.executeQuery();
            rs1.next();
            cardId1 = rs1.getInt(1);

            ps.setString(1, "C-1012");
            ps.setDate(2, Date.valueOf("2026-06-02"));
            ps.setDate(3, Date.valueOf("2029-06-02"));
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            cardId2 = rs2.getInt(1);
        }
        System.out.println("Cards data inserted");

        // Insert into members
        String insertMember = "INSERT INTO members(card_id, member_email, member_name, member_phone, member_address) VALUES (?, ?, ?, ?, ?) RETURNING member_id";
        int memberId1, memberId2;
        try (PreparedStatement ps = connection.prepareStatement(insertMember)) {
            ps.setInt(1, cardId1);
            ps.setString(2, "elen_jo@example.com");
            ps.setString(3, "Elen Jo");
            ps.setString(4, "31601234567");
            ps.setString(5, "Visweg 17, Utrecht");
            ResultSet rs1 = ps.executeQuery();
            rs1.next();
            memberId1 = rs1.getInt(1);

            ps.setInt(1, cardId2);
            ps.setString(2, "glen_marti@example.com");
            ps.setString(3, "Glen Marti");
            ps.setString(4, "31601234567");
            ps.setString(5, "Fruitweg 71, Utrecht");
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            memberId2 = rs2.getInt(1);

        }
        System.out.println("Members data inserted");

        // Insert into  copies
        String insertCopy = "INSERT INTO copies (copy_barcode, book_id, shelf_id) VALUES (?, ?, ?) RETURNING copy_id";
        int copyId1, copyId2;
        try (PreparedStatement ps = connection.prepareStatement(insertCopy)) {
            ps.setString(1, "BC-0042");
            ps.setInt(2, bookId1);
            ps.setInt(3, shelfId1);
            ResultSet rs1 = ps.executeQuery();
            rs1.next();
            copyId1 = rs1.getInt(1);

            ps.setString(1, "BC-0043");
            ps.setInt(2, bookId2);
            ps.setInt(3, shelfId2);
            ResultSet rs2 = ps.executeQuery();
            rs2.next();
            copyId2 = rs2.getInt(1);
        }
        System.out.println("Copies data inserted");

        // Insert into  borrows
        String insertBorrows = "INSERT INTO borrows(member_id, copy_id, borrowed_at, due_date, returned_at, fine_eur) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(insertBorrows)) {
            ps.setInt(1, memberId1);
            ps.setInt(2, copyId1);
            ps.setTimestamp(3, Timestamp.valueOf("2026-06-01 10:00:00"));
            ps.setTimestamp(4, Timestamp.valueOf("2026-07-01 10:00:00"));
            ps.setTimestamp(5, null);
            ps.setBigDecimal(6, BigDecimal.ZERO);
            ps.executeUpdate();

            ps.setInt(1, memberId2);
            ps.setInt(2, copyId2);
            ps.setTimestamp(3, Timestamp.valueOf("2026-04-04 10:00:00"));
            ps.setTimestamp(4, Timestamp.valueOf("2026-05-04 10:00:00"));
            ps.setTimestamp(5, null);
            ps.setBigDecimal(6, new BigDecimal("4.15"));
            ps.executeUpdate();
        }
        System.out.println("Borrows data inserted");

        // Insert into  book_authors
        String insertBookAuthor = "INSERT INTO book_authors(book_id, author_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(insertBookAuthor)) {
            ps.setInt(1, bookId1);
            ps.setInt(2, authorId1);
            ps.executeUpdate();

            ps.setInt(1, bookId2);
            ps.setInt(2, authorId1);
            ps.executeUpdate();

            ps.setInt(1, bookId2);
            ps.setInt(2, authorId2);
            ps.executeUpdate();
        }
        System.out.println("Book_author data inserted");

        // Insert into  book_tags
        String insertBookTag = "INSERT INTO book_tags(book_id, tag_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(insertBookTag)) {
            ps.setInt(1, bookId1);
            ps.setInt(2, tagId1);
            ps.executeUpdate();

            ps.setInt(1, bookId1);
            ps.setInt(2, tagId2);
            ps.executeUpdate();

            ps.setInt(1, bookId2);
            ps.setInt(2, tagId2);
            ps.executeUpdate();
        }
        System.out.println("Book_tag data inserted");
        System.out.println("All data successfully inserted");

    }

    private static void fetchData(Connection connection) throws SQLException{
        System.out.println("\nFetching data...");

        String sql = """
               SELECT
                   br.borrow_id,
                   m.member_name,
                   b.book_title,
                   br.borrowed_at,
                   br.due_date,
                   br.returned_at,
                   br.fine_eur
               FROM borrows br
               JOIN members m ON br.member_id = m.member_id
               JOIN copies c ON br.copy_id = c.copy_id
               JOIN books b ON c.book_id = b.book_id
               ORDER by br.borrow_id
               LIMIT 10
           """;

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int borrowId = rs.getInt("borrow_id");
                String memberName = rs.getString("member_name");
                String bookTitle = rs.getString("book_title");
                Timestamp borrowedAt = rs.getTimestamp("borrowed_at");
                Timestamp dueDate = rs.getTimestamp("due_date");
                Timestamp returnedAt = rs.getTimestamp("returned_at");
                BigDecimal fine = rs.getBigDecimal("fine_eur");

                System.out.println("Borrow #" + borrowId + " | Member: " + memberName + " | Book: " + bookTitle + " | Borrowed: " + borrowedAt + " | Due: " + dueDate + " | Returned: " + returnedAt + " | Fine: " + fine);
            }
        }
        System.out.println("Fetch completed.");
    }
}


