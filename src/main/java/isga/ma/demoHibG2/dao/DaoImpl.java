package isga.ma.demoHibG2.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import isga.ma.demoHibG2.entities.Client;
import isga.ma.demoHibG2.entities.Compte;
import isga.ma.demoHibG2.entities.Operation;
import isga.ma.demoHibG2.util.HibernateUtil;

public class DaoImpl {

    // Add a new Client
    public void addClient(Client client) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(client);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // Get Client by ID
    public Client getClientById(int codeClient) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Client client = null;
        try {
            client = session.get(Client.class, codeClient);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return client;
    }

    // Add a Compte to a Client
    public void addCompte(Compte compte, int codeClient) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            // Fetch the client by ID
            Client client = session.get(Client.class, codeClient);
            if (client != null) {
                // Link client to compte
                compte.setClient(client);
                // Save the compte
                session.save(compte);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // Get Compte by numCompte
    public Compte getCompteByNum(String numCompte) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Compte compte = null;
        try {
            compte = session.get(Compte.class, numCompte);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return compte;
    }

    // Add an Operation to a Compte
    public void addOperation(Operation operation, String numCompte) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            // Fetch the compte by numCompte
            Compte compte = session.get(Compte.class, numCompte);
            if (compte != null) {
                // Check operation type and update balance
                if ("Versement".equalsIgnoreCase(operation.getTypeOperation())) {
                    compte.setSolde(compte.getSolde() + operation.getMontant());
                } else if ("Retrait".equalsIgnoreCase(operation.getTypeOperation())) {
                    compte.setSolde(compte.getSolde() - operation.getMontant());
                }
                // Link compte to operation
                operation.setCompte(compte);
                // Save the operation
                session.save(operation);
                // Update the compte
                session.update(compte);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // Display Client info with comptes
    public void displayClientInfo(int codeClient) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Client client = session.get(Client.class, codeClient);
            if (client != null) {
                System.out.println("===== Client Info =====");
                System.out.println(client);
                System.out.println("\n--- Comptes ---");
                for (Compte compte : client.getComptes()) {
                    System.out.println(compte);
                    System.out.println("  Operations:");
                    for (Operation op : compte.getOperations()) {
                        System.out.println("    " + op);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
