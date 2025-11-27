package com.tournoi.services;

import java.util.Scanner;
import com.tournoi.models.*;

public class GestionEquipes {

    public static void ajouterEquipe(Tournoi tournoi, Scanner sc) {
        System.out.print("Nom de l'équipe : ");
        String nom = sc.nextLine();

        tournoi.getEquipes().add(new Equipe(nom));
        System.out.println("✔ Équipe ajoutée.");
    }

    public static void afficherEquipes(Tournoi t) {
        System.out.println("\n📌 Liste des équipes :");
        for (int i = 0; i < t.getEquipes().size(); i++) {
            System.out.println((i+1) + " - " + t.getEquipes().get(i));
        }
    }
}

