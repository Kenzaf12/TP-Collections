public class ClientFidel extends Client {
    private String codeFidelite;
    private float tauxReduction;

    public ClientFidel(int codeClient, String nomClient, String adrClient, String codeFidelite, float tauxReduction) {
        super(codeClient, nomClient, adrClient);
        this.codeFidelite = codeFidelite;
        this.tauxReduction = tauxReduction;
    }

    public String getCodeFidelite() { return codeFidelite; }
    public void setCodeFidelite(String codeFidelite) { this.codeFidelite = codeFidelite; }

    public float getTauxReduction() { return tauxReduction; }
    public void setTauxReduction(float tauxReduction) { this.tauxReduction = tauxReduction; }

    @Override
    public String toString() {
        return "ClientFidel{" +
                "codeClient=" + getCodeClient() +
                ", nomClient='" + getNomClient() + '\'' +
                ", adrClient='" + getAdrClient() + '\'' +
                ", telClient='" + getTelClient() + '\'' +
                ", listCommandes=" + getListCommandes() +
                ", codeFidelite='" + codeFidelite + '\'' +
                ", tauxReduction=" + tauxReduction +
                '}';
    }
}
