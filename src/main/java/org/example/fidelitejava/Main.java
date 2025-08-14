package org.example.fidelitejava;

import org.example.fidelitejava.dao.ClientDAO;
import org.example.fidelitejava.dao.CarteFideliteDAO;
import org.example.fidelitejava.model.Client;
import org.example.fidelitejava.model.CarteFidelite;
import org.example.fidelitejava.service.CarteFideliteService;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClientDAO clientDAO = new ClientDAO();
        CarteFideliteDAO carteDAO = new CarteFideliteDAO();
        CarteFideliteService service = new CarteFideliteService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Menu Carte de Fidélité ---");
            System.out.println("1. Lister clients actifs");
            System.out.println("2. Créer une carte pour un client");
            System.out.println("3. Lister cartes de fidélité");
            System.out.println("4. Ajouter points");
            System.out.println("5. Utiliser points");
            System.out.println("6. Voir les cartes d’un client");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            int choix = sc.nextInt();
            sc.nextLine();

            try {
                switch (choix) {
                    case 1:
                        List<Client> clients = clientDAO.getTousClients();
                        clients.forEach(System.out::println);
                        break;

                    case 2:
                        clients = clientDAO.getTousClients();
                        for (int i = 0; i < clients.size(); i++)
                            System.out.println((i + 1) + ". " + clients.get(i));
                        System.out.print("Sélection client : ");
                        int choixClient = sc.nextInt();
                        sc.nextLine();
                        Client client = clients.get(choixClient - 1);

                        System.out.print("Numéro de carte : ");
                        String numCarte = sc.nextLine();
                        CarteFidelite carte = new CarteFidelite(client.getId(), numCarte, new Date(System.currentTimeMillis()));
                        carteDAO.ajouterCarte(carte);
                        System.out.println("Carte créée pour " + client.getNomComplet());
                        break;

                    case 3:
                        List<CarteFidelite> cartes = carteDAO.getToutesCartesAvecClient();
                        cartes.forEach(c -> System.out.println(c.getId() + " - " + c.getNumeroCarte() + " (" + c.getNomClient() + ") - " + c.getPointsCumules() + " pts - " + c.getNiveau()));
                        break;

                    case 4:
                        cartes = carteDAO.getToutesCartesAvecClient();
                        for (int i = 0; i < cartes.size(); i++)
                            System.out.println((i + 1) + ". " + cartes.get(i).getNumeroCarte() + " (" + cartes.get(i).getNomClient() + ")");
                        System.out.print("Choix carte : ");
                        int choixCarte = sc.nextInt();
                        System.out.print("Montant achat (€) : ");
                        double montant = sc.nextDouble();
                        CarteFidelite carteAjout = cartes.get(choixCarte - 1);
                        int points = service.calculerPoints(montant);
                        carteDAO.ajouterPoints(carteAjout.getId(), points);
                        service.mettreAJourNiveau(carteAjout);
                        System.out.println(points + " points ajoutés !");
                        break;

                    case 5:
                        cartes = carteDAO.getToutesCartesAvecClient();
                        for (int i = 0; i < cartes.size(); i++)
                            System.out.println((i + 1) + ". " + cartes.get(i).getNumeroCarte() + " (" + cartes.get(i).getNomClient() + ")");
                        System.out.print("Choix carte : ");
                        choixCarte = sc.nextInt();
                        System.out.print("Points à utiliser : ");
                        int pts = sc.nextInt();
                        carteDAO.utiliserPoints(cartes.get(choixCarte - 1).getId(), pts);
                        System.out.println(pts + " points utilisés !");
                        break;

                    case 6: // Voir cartes d’un client
                        System.out.print("ID du client à consulter : ");
                        int idClient = sc.nextInt();
                        sc.nextLine();

                        List<CarteFidelite> cartesClient = carteDAO.getCartesParClientId(idClient);
                        if (cartesClient.isEmpty()) {
                            System.out.println("Aucune carte trouvée pour ce client.");
                        } else {
                            for (CarteFidelite c : cartesClient) {
                                System.out.println("Carte n°" + c.getNumeroCarte() +
                                        " | Niveau : " + c.getNiveau() +
                                        " | Points : " + c.getPointsCumules() +
                                        " | Active : " + (c.isActive() ? "Oui" : "Non"));
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Au revoir !");
                        return;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
