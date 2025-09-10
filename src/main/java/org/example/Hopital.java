package org.example;

import java.util.PriorityQueue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Hopital {
    public static void main(String[] args) {

        // PriorityQueue avec un comparateur personnalisé (ordre décroissant de gravité)
        PriorityQueue<Patient> fileAttente = new PriorityQueue<>(
                (p1, p2) -> Integer.compare(p2.gravite, p1.gravite)
        );

        //Ajout de Patient
        fileAttente.add(new Patient("Alice", 30, 1));
        fileAttente.add(new Patient("Alice", 65, 3));
        fileAttente.add(new Patient("Alice", 40, 2));
        fileAttente.add(new Patient("Alice", 55, 3));
        fileAttente.add(new Patient("Alice", 25, 1));

        // Affichage de la file d’attente (pas forcément triée directement)
        System.out.println("Patient en attente (ordre interne de la PriorityQueue ) :");
        fileAttente.forEach(System.out::println);

        // Traitement des patients par ordre de priorité
        System.out.println("\nTraitement des patients :");
        while (!fileAttente.isEmpty()) {
            Patient p= fileAttente.poll(); // rétirer le plus prioritaire
            System.out.println(" -> Consultation de :" + p);
        }
    }
}