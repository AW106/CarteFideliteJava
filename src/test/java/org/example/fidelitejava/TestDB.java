package org.example.fidelitejava;

import java.sql.Connection;
import java.sql.SQLException;

public class TestDB {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("✅ Connexion réussie à MySQL !");
        } catch (SQLException e) {
            System.out.println("❌ Erreur de connexion !");
            e.printStackTrace(); // Cette fois, ça fonctionne
        }
    }
}
