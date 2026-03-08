package isga.ma.demoHibG2.dao;

import java.util.List;

import isga.ma.demoHibG2.entities.Client;

public class TestDao {

    public static void main(String[] args) {
        
        ClientDao clientDao = new ClientDao();
        
        // ============ CREATE - Insert some clients ============
        System.out.println("====== INSERTION DES CLIENTS ======");
        
        Client client1 = new Client("Benali", "Ahmed", "Casablanca", "0612345678");
        Client client2 = new Client("Zahra", "Fatima", "Rabat", "0623456789");
        Client client3 = new Client("Alaoui", "Mohamed", "Marrakech", "0634567890");
        
        clientDao.create(client1);
        clientDao.create(client2);
        clientDao.create(client3);
        
        System.out.println("3 clients insérés avec succès!");
        
        // ============ READ - Find all clients ============
        System.out.println("\n====== LISTE DES CLIENTS ======");
        
        List<Client> clients = clientDao.findAll();
        for (Client c : clients) {
            System.out.println(c);
        }
        
        // ============ READ - Find by ID ============
        System.out.println("\n====== RECHERCHE PAR ID ======");
        
        Client foundClient = clientDao.findById(1);
        if (foundClient != null) {
            System.out.println("Client trouvé: " + foundClient);
        }
        
        // ============ UPDATE - Modify a client ============
        System.out.println("\n====== MISE A JOUR ======");
        
        if (foundClient != null) {
            foundClient.setNomClient("Benali Updated");
            foundClient.setAdresseClient("Fes");
            clientDao.update(foundClient);
            System.out.println("Client mis à jour: " + clientDao.findById(1));
        }
        
        // ============ DELETE - Remove a client ============
        System.out.println("\n====== SUPPRESSION ======");
        
        clientDao.deleteById(3);
        System.out.println("Client avec ID 3 supprimé!");
        
        // ============ Final list ============
        System.out.println("\n====== LISTE FINALE DES CLIENTS ======");
        
        clients = clientDao.findAll();
        for (Client c : clients) {
            System.out.println(c);
        }
        
        System.out.println("\n====== TEST TERMINÉ ======");
    }

}
