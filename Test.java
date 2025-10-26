import java.io.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class Test {
    public static void main(String[] args) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            Commande cmd1 = new Commande(101, sdf.parse("15/01/2024"), "FournisseurA");
            Commande cmd2 = new Commande(102, sdf.parse("10/01/2024"), "FournisseurB");
            Commande cmd3 = new Commande(103, sdf.parse("20/01/2024"), "FournisseurC");
            Commande cmd4 = new Commande(101, sdf.parse("25/01/2024"), "FournisseurD");

            Client client1 = new Client(1, "Mohamed", "Casablanca");
            ClientFidel client2 = new ClientFidel(2, "Fatima", "Rabat", "FID123", 10.0f);

            client1.enregistrerCommande(cmd1);
            client1.enregistrerCommande(cmd2);
            client2.enregistrerCommande(cmd3);
            client2.enregistrerCommande(cmd4);

            Collections.sort(client1.getListCommandes());
            System.out.println("Commandes triées pour client1:");
            for (Commande cmd : client1.getListCommandes()) {
                System.out.println(cmd);
            }

            Set<Commande> setCommandes = new HashSet<>();
            setCommandes.add(cmd1);
            setCommandes.add(cmd2);
            setCommandes.add(cmd1);
            setCommandes.add(cmd3);
            System.out.println("\nSet de commandes (sans doublons): " + setCommandes.size());

            Map<Integer, Client> mapClients = new HashMap<>();
            mapClients.put(client1.getCodeClient(), client1);
            mapClients.put(client2.getCodeClient(), client2);

            FileWriter writer = new FileWriter("clients.txt");
            writer.write("Liste des clients:\n");
            for (Client client : mapClients.values()) {
                writer.write(client.toString() + "\n");
            }
            writer.close();

            System.out.println("\nContenu du fichier clients.txt:");
            BufferedReader reader = new BufferedReader(new FileReader("clients.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
