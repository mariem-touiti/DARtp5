# TP5 – Activité 5-1 : Service de conversion de devise avec Java RMI


## Objectif

Développer une application répartie avec **Java RMI** (Remote Method Invocation) : le serveur offre un service distant qui convertit un montant en **euros** vers le **dinar**, et le client invoque cette méthode comme si l'objet était local.

Cycle de vie d'un service RMI : **interface distante → implémentation → enregistrement dans l'annuaire → invocation par le client**.

## Structure

```
votreNomPrenom_LSI3_DevAppReparties
 ├── RMIConversion_Server
 │    └── src
 │         ├── rmiService
 │         │     ├── IConversion.java      // interface distante
 │         │     └── ConversionImpl.java   // implémentation
 │         └── rmiServer
 │               └── ConversionServer.java
 ├── RMIConversion_Client
 │    └── src
 │         └── rmiClient
 │               └── ConversionClient.java
 └── conversionClient.jar                  // contient seulement IConversion
```

## Étape 2 : Développement du serveur

### Interface distante `IConversion`
Elle hérite de `Remote`, et chaque méthode déclare `RemoteException`.

```java
public interface IConversion extends Remote {
    double convertirMontant(double mt) throws RemoteException;
}
```

### Implémentation `ConversionImpl`
Elle hérite de `UnicastRemoteObject` (pour que l'objet soit accessible à distance) et implémente `IConversion`. Le taux utilisé est **1 EUR = 3.4 TND**.

### Serveur `ConversionServer`
1. active l'annuaire RMI : `LocateRegistry.createRegistry(1099)` ;
2. crée une instance de `ConversionImpl` ;
3. publie sa référence dans l'annuaire : `Naming.rebind("rmi://localhost:1099/ConversionService", objet)`.

## Étape 3 : Développement du client

### Exporter l'interface dans un JAR
Le client a besoin **uniquement de l'interface** `IConversion` (pas de `ConversionImpl`).
Dans IntelliJ, après `Build` → `Build Project`, dans le Terminal du projet serveur :

```
cd out\production\RMIConversion_Server
jar cf conversionClient.jar rmiService\IConversion.class
```

### Ajouter le JAR au projet client
`File` → `Project Structure` → `Modules` → `Dependencies` → `+` → `JARs or Directories` → choisir `conversionClient.jar` → `OK`.

### Client `ConversionClient`
1. cherche l'objet distant dans l'annuaire : `Naming.lookup("rmi://localhost:1099/ConversionService")` ;
2. invoque la méthode distante `convertirMontant(500)` et affiche le résultat.

## Étape 4 : Exécution

1. Lancer `ConversionServer` (projet serveur).
2. Lancer `ConversionClient` (projet client).

### Serveur



Le serveur démarre l'annuaire RMI, publie le service, puis affiche chaque demande de conversion reçue.

### Client



Le client trouve l'objet distant et reçoit le résultat : `500.0 EUR = 1700.0 TND`.

## Synthèse

Avec RMI, le client appelle `convertirMontant(500)` comme une méthode locale, mais elle s'exécute sur le serveur. Le client ne connaît que l'**interface** `IConversion` (fournie par le JAR) : l'implémentation reste sur le serveur.
L'annuaire **RMI registry** fait le lien entre les deux : le serveur y publie l'objet sous un nom, et le client le retrouve avec ce nom pour obtenir un **stub** qui transmet les appels au serveur.
