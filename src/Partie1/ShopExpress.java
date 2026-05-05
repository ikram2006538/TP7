package Partie1;

public class ShopExpress {

  
    public double effectuerPaiement(double montant, double solde) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        if (montant > solde) {
            throw new ArithmeticException("Solde insuffisant");
        }
        return solde - montant;
    }


    public double lireMontant(String valeur) {
        try {
            double montant = Double.parseDouble(valeur);
            if (montant < 0) {
                throw new IllegalArgumentException("Le montant ne peut pas être négatif");
            }
            return montant;
        } catch (NumberFormatException e) {
            System.out.println("la Valeur n'est pas  numérique ");
            return 0;
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
            return 0;
        }
    }

    public double lireMontantAvecPropagation(String valeur) throws NumberFormatException, IllegalArgumentException {
        double montant = Double.parseDouble(valeur);
        if (montant < 0) {
            throw new IllegalArgumentException(" interdit Montant négatif");
        }
        return montant;
    }

   
    public double lireTransaction(double[] tab, int index) {
        return tab[index];
    }

    public static void main(String[] args) {
        ShopExpress shop = new ShopExpress();

       
        System.out.println("\n Partie 1 ");
        try {
            double nouveauSolde = shop.effectuerPaiement(150, 100);
            System.out.println("Paiement réussi, nouveau solde : " + nouveauSolde);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur montant : " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Erreur solde : " + e.getMessage());
        } finally {
            System.out.println("Fin de la transaction");
        }


        System.out.println("\n \n Partie 2 ");
        double m = shop.lireMontant("abc");
        System.out.println("Montant lu : " + m);

      
        System.out.println("\n \n Partie 3 ");
        try {
            double montant = shop.lireMontantAvecPropagation("abc");
            System.out.println("Montant : " + montant);
        } catch (NumberFormatException e) {
            System.out.println(" pas un nombre ");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("\n \n Partie 4 ");
        double[] transactions = {10.5, 20.0, 30.0};
        try {
            double valeur = shop.lireTransaction(transactions, 5);
            System.out.println("Transaction : " + valeur);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : l'indice n'existe pas dans le tableau");
        } catch (NullPointerException e) {
            System.out.println("Erreur : le tableau n'est pas initialisé");
        }
    }
}