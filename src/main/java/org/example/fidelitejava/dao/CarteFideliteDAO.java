
package org.example.fidelitejava.dao;

import org.example.fidelitejava.DBConnection;
import org.example.fidelitejava.model.CarteFidelite;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarteFideliteDAO {

    public void ajouterCarte(CarteFidelite carte) throws SQLException {
        String sql = "INSERT INTO cartes_fidelite (client_id, numero_carte, date_activation) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, carte.getClientId());
            stmt.setString(2, carte.getNumeroCarte());
            stmt.setDate(3, carte.getDateActivation());
            stmt.executeUpdate();
        }
    }

    public List<CarteFidelite> getToutesCartesAvecClient() throws SQLException {
        List<CarteFidelite> cartes = new ArrayList<>();
        String sql = "SELECT cf.*, c.nom, c.prenom FROM cartes_fidelite cf " +
                "JOIN clients c ON cf.client_id = c.id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                CarteFidelite carte = new CarteFidelite(
                        rs.getInt("client_id"),
                        rs.getString("numero_carte"),
                        rs.getDate("date_activation")
                );
                carte.setId(rs.getInt("id"));
                carte.setPointsCumules(rs.getInt("points_cumules"));
                carte.setNiveau(rs.getString("niveau"));
                carte.setNomClient(rs.getString("prenom") + " " + rs.getString("nom"));
                cartes.add(carte);
            }
        }
        return cartes;
    }

    public void ajouterPoints(int carteId, int points) throws SQLException {
        String sql = "UPDATE cartes_fidelite SET points_cumules = points_cumules + ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, points);
            stmt.setInt(2, carteId);
            stmt.executeUpdate();
        }
    }

    public void utiliserPoints(int carteId, int points) throws SQLException {
        String sql = "UPDATE cartes_fidelite SET points_utilises = points_utilises + ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, points);
            stmt.setInt(2, carteId);
            stmt.executeUpdate();
        }
    }
    public List<CarteFidelite> getCartesParClientId(int clientId) throws SQLException {
        List<CarteFidelite> cartes = new ArrayList<>();
        String sql = "SELECT cf.*, c.nom, c.prenom FROM cartes_fidelite cf " +
                "JOIN clients c ON cf.client_id = c.id WHERE c.id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                CarteFidelite carte = new CarteFidelite(
                        rs.getInt("client_id"),
                        rs.getString("numero_carte"),
                        rs.getDate("date_activation")
                );
                carte.setId(rs.getInt("id"));
                carte.setPointsCumules(rs.getInt("points_cumules"));
                carte.setNiveau(rs.getString("niveau"));
                carte.setNomClient(rs.getString("prenom") + " " + rs.getString("nom"));
                cartes.add(carte);
            }
        }
        return cartes;
    }


}
