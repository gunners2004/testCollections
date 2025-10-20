package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pharmacy myPharmacy = new Pharmacy();
        Medication aspirin = new Medication("Aspirin", 50.0, 100);
        Medication paracetamol = new Medication("Pharazetomol", 35.5, 200);
        Medication ibuprofen = new Medication("Ibuprophen", 80.0, 150);

        myPharmacy.saveMedication(aspirin);
        myPharmacy.saveMedication(paracetamol);
        myPharmacy.saveMedication(ibuprofen);

        System.out.println("All Pharmacy: " + myPharmacy.getCount()); // -> 3

        myPharmacy.printAllMedications();

        System.out.println("\nAspirin'...");
        Medication foundMed = myPharmacy.findMedication("Aspirin");
        if (foundMed != null) {
            System.out.println("Founded " + foundMed);
        } else {
            System.out.println("Pharmacy Not Found.");
        }

        System.out.println("\nSearch Analgin");
        Medication notFoundMed = myPharmacy.findMedication("Analgin");
        if (notFoundMed == null) {
            System.out.println("Analgin Not Found.");
        }

        System.out.println("\nDelete Pharazetomol...'...");
        myPharmacy.deleteMedication("Pharazetomol");


        System.out.println("Now Pharmacy " + myPharmacy.getCount()); // -> 2


        myPharmacy.printAllMedications();
    }
}