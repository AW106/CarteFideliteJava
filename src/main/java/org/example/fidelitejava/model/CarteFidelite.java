package org.example.fidelitejava.model;

import java.sql.Date;

public class CarteFidelite {
    private int id;
    private int clientId;
    private String numeroCarte;
    private int pointsCumules;
    private int pointsUtilises;
    private String niveau;
    private Date dateActivation;
    private boolean active;
    private String nomClient;

    public CarteFidelite(int clientId, String numeroCarte, Date dateActivation) {
        this.clientId = clientId;
        this.numeroCarte = numeroCarte;
        this.dateActivation = dateActivation;
        this.pointsCumules = 0;
        this.pointsUtilises = 0;
        this.niveau = "Bronze";
        this.active = true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClientId() { return clientId; }
    public String getNumeroCarte() { return numeroCarte; }

    public int getPointsCumules() { return pointsCumules; }
    public void setPointsCumules(int pointsCumules) { this.pointsCumules = pointsCumules; }

    public int getPointsUtilises() { return pointsUtilises; }
    public void setPointsUtilises(int pointsUtilises) { this.pointsUtilises = pointsUtilises; }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public Date getDateActivation() { return dateActivation; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }
}
