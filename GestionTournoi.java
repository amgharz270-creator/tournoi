package com.tournoi.services;

import com.tournoi.models.*;

public class GestionTournoi {
    public static void afficherClassement(Tournoi t) {
        System.out.println("\n🏆 CLASSEMENT :");

        t.getEquipes().stream()
            .sorted((a, b) -> b.getPoints() - a.getPoints())
            .forEach(e -> System.out.println(e));
    }
}

