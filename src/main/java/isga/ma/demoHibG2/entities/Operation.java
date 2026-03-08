package isga.ma.demoHibG2.entities;

import java.util.Date;

public class Operation {
    private int codeOperation;
    private Date dateOperation;
    private String typeOperation;
    private double montant;
    private Compte compte;

    public Operation() {
    }

    public Operation(Date dateOperation, String typeOperation, double montant) {
        this.dateOperation = dateOperation;
        this.typeOperation = typeOperation;
        this.montant = montant;
    }

    public int getCodeOperation() {
        return codeOperation;
    }

    public void setCodeOperation(int codeOperation) {
        this.codeOperation = codeOperation;
    }

    public Date getDateOperation() {
        return dateOperation;
    }

    public void setDateOperation(Date dateOperation) {
        this.dateOperation = dateOperation;
    }

    public String getTypeOperation() {
        return typeOperation;
    }

    public void setTypeOperation(String typeOperation) {
        this.typeOperation = typeOperation;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Compte getCompte() {
        return compte;
    }

    public void setCompte(Compte compte) {
        this.compte = compte;
    }

    @Override
    public String toString() {
        return "Operation [codeOperation=" + codeOperation + ", dateOperation=" + dateOperation 
                + ", typeOperation=" + typeOperation + ", montant=" + montant + "]";
    }
}
