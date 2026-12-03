package rmiClient;

import rmiService.IConversion;

import java.rmi.Naming;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            // ii. Chercher la référence de l'objet distant dans l'annuaire RMI
            IConversion stub = (IConversion) Naming.lookup("rmi://localhost:1099/ConversionService");
            System.out.println("Référence de l'objet distant trouvée.");

            // iii. Invoquer la méthode distante convertirMontant(500)
            double montant = 500;
            double resultat = stub.convertirMontant(montant);

            System.out.println(montant + " EUR = " + resultat + " TND");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}