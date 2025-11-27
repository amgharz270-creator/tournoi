package com.tournoi.services;

import java.util.Scanner;
import com.tournoi.models.*;

public class GestionMatchs {

    public static void genererMatchs(Tournoi t) {
        t.getMatchs().clear();

        for (int i = 0; i < t.getEquipes().size(); i++) {
            for (int j = i + 1; j < t.getEquipes().size(); j++) {
                t.getMatchs().add(new Match(t.getEquipes().get(i), t.getEquipes().get(j)));
            }
        }

        System.out.println("✔ Matchs générés !");
    }

    public static void afficherMatchs(Tournoi t) {
        System.out.println("\n📌 Liste des matchs :");
        int i = 1;
        for (Match m : t.getMatchs()) {
            System.out.println(i++ + " - " + m);
        }
    }

    public static void entrerScores(Tournoi t, Scanner sc) {
        afficherMatchs(t);

        System.out.print("\nNuméro du match : ");
        int index = sc.nextInt();
        sc.nextLine();

        Match m = t.getMatchs().get(index - 1);

        System.out.print("Score de " + m.getEquipe1().getNom() + " : ");
        int s1 = sc.nextInt();

        System.out.print("Score de " + m.getEquipe2().getNom() + " : ");
        int s2 = sc.nextInt();

        m.setScores(s1, s2);
        System.out.println("✔ Score enregistré.");
    }
}

