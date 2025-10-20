package org.example;

import java.util.HashMap;
import java.util.Map;

public class Pharmacy {
    private Map<String, Medication> medicationStock = new HashMap<>();

    public int getCount() {
        return medicationStock.size();
    }

    public void saveMedication(Medication medication) {
        if (medication != null && medication.getName() != null) {
            medicationStock.put(medication.getName(), medication);
        }
    }

    public Medication findMedication(String medicationName) {
        return medicationStock.get(medicationName);
    }

    public void deleteMedication(String medicationName) {
        medicationStock.remove(medicationName);
    }

    public void printAllMedications() {
        System.out.println("Medications Corb");
        if (medicationStock.isEmpty())
            System.out.println("Medications Empty");
        for (Medication medication : medicationStock.values()) {
            System.out.println(medication);
        }
    }
}



