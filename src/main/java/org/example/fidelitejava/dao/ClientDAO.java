package org.example.fidelitejava.dao;

import org.example.fidelitejava.DBConnection;
import org.example.fidelitejava.model.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {

    public List<Client> getTousClients() throws SQLException {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT id, nom, prenom, email FROM clients WHERE actif = 1";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                clients.add(new Client(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email")
                ));
            }
        }
        return clients;
    }
}
