package isga.ma.demoHibG2.entities;

import java.util.HashSet;
import java.util.Set;

public class Client {
    private int codeClient;
    private String nomClient;
    private String prenomClient;
    private String adresseClient;
    private String numTelClient;
    private Set<Compte> comptes = new HashSet<>();

    public Client() {
    }

    public Client(String nomClient, String prenomClient, String adresseClient, String numTelClient) {
        this.nomClient = nomClient;
        this.prenomClient = prenomClient;
        this.adresseClient = adresseClient;
        this.numTelClient = numTelClient;
    }

    public int getCodeClient() {
        return codeClient;
    }

    public void setCodeClient(int codeClient) {
        this.codeClient = codeClient;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getPrenomClient() {
        return prenomClient;
    }

    public void setPrenomClient(String prenomClient) {
        this.prenomClient = prenomClient;
    }

    public String getAdresseClient() {
        return adresseClient;
    }

    public void setAdresseClient(String adresseClient) {
        this.adresseClient = adresseClient;
    }

    public String getNumTelClient() {
        return numTelClient;
    }

    public void setNumTelClient(String numTelClient) {
        this.numTelClient = numTelClient;
    }

    public Set<Compte> getComptes() {
        return comptes;
    }

    public void setComptes(Set<Compte> comptes) {
        this.comptes = comptes;
    }

    @Override
    public String toString() {
        return "Client [codeClient=" + codeClient + ", nomClient=" + nomClient + ", prenomClient=" + prenomClient
                + ", adresseClient=" + adresseClient + ", numTelClient=" + numTelClient + "]";
    }
}
