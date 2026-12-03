package rmiService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

// Implémentation du service distant
public class ConversionImpl extends UnicastRemoteObject implements IConversion {

    // Taux de change : 1 euro = 3.4 dinars (valeur fixe pour le TP)
    private static final double TAUX = 3.4;

    public ConversionImpl() throws RemoteException {
        super();
    }

    @Override
    public double convertirMontant(double mt) throws RemoteException {
        double resultat = mt * TAUX;
        System.out.println("Demande de conversion : " + mt + " EUR -> " + resultat + " TND");
        return resultat;
    }
}