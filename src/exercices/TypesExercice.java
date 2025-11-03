package exercices;

public class TypesExercice {
    public static void displayProducts () {

        final double tva = 20;
        final double tvaPourcent = tva / 100.0;


        int appleQuantity = 6;
        int breadQuantity = 2;
        int milkQuantity = 3;

        double applePrice = 0.8;
        double breadPrice = 1.5;
        double milkPrice = 1.2;


        double appleTotalPrice = appleQuantity * applePrice;
        double breadTotalPrice = breadQuantity * breadPrice;
        double milkTotalPrice = milkQuantity * milkPrice;

        double totalHT = appleTotalPrice + breadTotalPrice + milkTotalPrice;
        double totalTVA = totalHT + tvaPourcent;
        double totalTTC = totalTVA + tvaPourcent;

        System.out.println("Pommes (" + appleQuantity + " x " + applePrice + "€) = " + appleTotalPrice);
        System.out.println("Bread (" + breadQuantity + "x" + breadPrice + "€) = " + breadTotalPrice);
        System.out.println("Milk (" + milkQuantity + " x " + milkPrice + "€) = " + milkTotalPrice);
        System.out.println("Total HT: " + totalHT + "€" );
        System.out.println("Total avec TVA : " +   totalTVA + "€" );
    }
}



