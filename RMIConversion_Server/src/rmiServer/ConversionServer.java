package rmiServer;

import rmiService.ConversionImpl;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ConversionServer {

    public static void main(String[] args) {
        try {
            // i. Activer l'annuaire RMIRegistry sur le port 1099
            LocateRegistry.createRegistry(1099);
            System.out.println("Annuaire RMI démarré sur le port 1099");

            // ii. Créer une instance de ConversionImpl
            ConversionImpl objet = new ConversionImpl();

            // iii. Publier la référence de l'objet dans l'annuaire
            Naming.rebind("rmi://localhost:1099/ConversionService", objet);
            System.out.println("Service de conversion publié : rmi://localhost:1099/ConversionService");
            System.out.println("Serveur prêt, en attente des clients...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}