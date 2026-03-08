package isga.ma.demoHibG2;

import java.util.Date;

import isga.ma.demoHibG2.dao.DaoImpl;
import isga.ma.demoHibG2.entities.Client;
import isga.ma.demoHibG2.entities.CompteCourant;
import isga.ma.demoHibG2.entities.CompteEpargne;
import isga.ma.demoHibG2.entities.Operation;

public class TestBanque {

    public static void main(String[] args) {
        DaoImpl dao = new DaoImpl();

         Client client = new Client("MOURAD", "ABIR", "oujda", "0610045678");
        dao.addClient(client);
        System.out.println("Client sauvgardé avec succes: " + client);
        int codeClient = client.getCodeClient();

        CompteCourant cc = new CompteCourant("cc1", new Date(), 1000.0, 500);
        dao.addCompte(cc, codeClient);
        System.out.println("Compte courant ajouté avec succes: " + cc);

        CompteEpargne ce = new CompteEpargne("ce1", new Date(), 5000.0, 5);
        dao.addCompte(ce, codeClient);
        System.out.println("Compte epargne ajouté: " + ce);

        Operation versement = new Operation(new Date(), "Versement", 500.0);
        dao.addOperation(versement, "cc1");
        System.out.println("Versement operation performed on cc1");

        Operation retrait = new Operation(new Date(), "Retrait", 200.0);
        dao.addOperation(retrait, "ce1");
        System.out.println("Retrait operation performed on ce1");

        System.out.println("\n$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
        dao.displayClientInfo(codeClient);

        System.out.println("\n$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
        System.out.println("FIN TEST");
    }
}
