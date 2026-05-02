package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.time.LocalDate;

public class ClientDemo {

    // Build SessionFactory once from hibernate.cfg.xml
    private static SessionFactory factory = new Configuration()
                                                .configure()
                                                .buildSessionFactory();

    // ── I. INSERT ──────────────────────────────────────────────
    public static int insertLibrary(Library lib) {
        Transaction tx = null;
        int newId = -1;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            newId = (int) session.save(lib); 
            newId = (int) session.save(lib); // auto-generates the ID
            tx.commit();
            System.out.println("\n✔ INSERT SUCCESS — New record ID: " + newId);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("✘ INSERT FAILED: " + e.getMessage());
        }
        return newId;
    }

    // ── II. DELETE BY ID ───────────────────────────────────────
    public static void deleteLibrary(int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            Library lib = session.get(Library.class, id);  // fetch by ID
            if (lib != null) {
                session.delete(lib);
                tx.commit();
                System.out.println("\n✔ DELETE SUCCESS — Record with ID " + id + " deleted.");
            } else {
                System.out.println("\n✘ DELETE FAILED — No record found with ID: " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("✘ DELETE FAILED: " + e.getMessage());
        }
    }

    // ── MAIN ───────────────────────────────────────────────────
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   LIBRARY HIBERNATE DEMO");
        System.out.println("========================================");

        // I. INSERT a new record
        System.out.println("\n>>> OPERATION I: INSERT");
        Library lib = new Library(
            "Clean Code",
            "A handbook of agile software craftsmanship",
            LocalDate.of(2024, 6, 15),
            "Available",
            "Robert C. Martin",
            "978-0132350884",
            "Software Engineering"
        );
        int insertedId = insertLibrary(lib);

        // II. DELETE the record we just inserted
        System.out.println("\n>>> OPERATION II: DELETE (ID = " + insertedId + ")");
        deleteLibrary(insertedId);

        System.out.println("\n========================================");
        System.out.println("   DEMO COMPLETE");
        System.out.println("========================================");

        factory.close();
    }
}