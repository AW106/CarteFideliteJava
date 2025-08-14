package org.example.fidelitejava.service;

import org.example.fidelitejava.model.CarteFidelite;

public class CarteFideliteService {

    public void mettreAJourNiveau(CarteFidelite carte) {
        int points = carte.getPointsCumules();
        if (points < 100) carte.setNiveau("Bronze");
        else if (points < 500) carte.setNiveau("Silver");
        else if (points < 1000) carte.setNiveau("Gold");
        else carte.setNiveau("Platinum");
    }

    public int calculerPoints(double montant) {
        return (int) montant; // 1€ = 1 point
    }
}
