package isga.ma.demoHibG2.entities;

import java.util.Date;

public class CompteCourant extends Compte {
    private int decouvert;

    public CompteCourant() {
    }

    public CompteCourant(String numCompte, Date dateCreation, double solde, int decouvert) {
        super(numCompte, dateCreation, solde);
        this.decouvert = decouvert;
    }

    public int getDecouvert() {
        return decouvert;
    }

    public void setDecouvert(int decouvert) {
        this.decouvert = decouvert;
    }

    @Override
    public String toString() {
        return "CompteCourant [numCompte=" + getNumCompte() + ", dateCreation=" + getDateCreation() 
                + ", solde=" + getSolde() + ", decouvert=" + decouvert + "]";
    }
}
