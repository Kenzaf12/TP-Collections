import java.util.ArrayList;
import java.util.List;

public class Client {
    private int codeClient;
    private String nomClient;
    private String adrClient;
    private String telClient;
    private List<Commande> listCommandes;

    public Client(int codeClient, String nomClient, String adrClient) {
        this.codeClient = codeClient;
        this.nomClient = nomClient;
        this.adrClient = adrClient;
        this.listCommandes = new ArrayList<>();
    }

    public int getCodeClient() { return codeClient; }
    public void setCodeClient(int codeClient) { this.codeClient = codeClient; }

    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public String getAdrClient() { return adrClient; }
    public void setAdrClient(String adrClient) { this.adrClient = adrClient; }

    public String getTelClient() { return telClient; }
    public void setTelClient(String telClient) { this.telClient = telClient; }

    public List<Commande> getListCommandes() { return listCommandes; }

    public void enregistrerCommande(Commande commande) {
        listCommandes.add(commande);
    }

    public boolean supprimerCommande(int numCommande) {
        for (Commande cmd : listCommandes) {
            if (cmd.getNumCommande() == numCommande) {
                listCommandes.remove(cmd);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Client{" +
                "codeClient=" + codeClient +
                ", nomClient='" + nomClient + '\'' +
                ", adrClient='" + adrClient + '\'' +
                ", telClient='" + telClient + '\'' +
                ", listCommandes=" + listCommandes +
                '}';
    }
}