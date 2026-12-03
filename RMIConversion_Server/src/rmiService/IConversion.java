package rmiService;

import java.rmi.Remote;
import java.rmi.RemoteException;

// Interface distante : définit le service offert aux clients
public interface IConversion extends Remote {

    double convertirMontant(double mt) throws RemoteException;
}