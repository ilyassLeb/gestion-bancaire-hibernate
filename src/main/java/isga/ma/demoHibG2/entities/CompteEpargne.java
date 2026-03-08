package isga.ma.demoHibG2.entities;

import java.util.Date;

public class CompteEpargne extends Compte {
    private int tauxInteret;

    public CompteEpargne() {
    }

    public CompteEpargne(String numCompte, Date dateCreation, double solde, int tauxInteret) {
        super(numCompte, dateCreation, solde);
        this.tauxInteret = tauxInteret;
    }

    public int getTauxInteret() {
        return tauxInteret;
    }

    public void setTauxInteret(int tauxInteret) {
        this.tauxInteret = tauxInteret;
    }

    @Override
    public String toString() {
        return "CompteEpargne [numCompte=" + getNumCompte() + ", dateCreation=" + getDateCreation() 
                + ", solde=" + getSolde() + ", tauxInteret=" + tauxInteret + "]";
    }
}
