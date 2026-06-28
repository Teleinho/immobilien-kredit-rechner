package com.teodor.kreditrechner;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Immobilien Kredit-Rechner (Sparkasse Berlin) ===\n");

        System.out.print("Kaufpreis (Cena stana u EUR): ");
        double kaufpreis = scanner.nextDouble();

        System.out.print("Eigenkapital (Tvoj ulog u EUR): ");
        double eigenkapital = scanner.nextDouble();

        if (eigenkapital >= kaufpreis) {
            System.out.println("Eigenkapital ne moze biti veci od cene stana.");
            return;
        }

        System.out.print("Laufzeit (Otplata u godinama, npr. 20): ");
        int laufzeit = scanner.nextInt();

        System.out.println("Zinsbindung (Period fiksne kamate):");
        System.out.println("  1) 5 godina");
        System.out.println("  2) 10 godina (preporuka)");
        System.out.println("  3) 15 godina");
        System.out.println("  4) 20 godina");
        System.out.print("Izbor (1-4): ");
        int izbor = scanner.nextInt();

        int zinsbindung = switch (izbor) {
            case 1 -> 5;
            case 3 -> 15;
            case 4 -> 20;
            default -> 10;
        };

        Immobilie immo = new Immobilie(kaufpreis, eigenkapital, laufzeit, zinsbindung);

        double monatsrate   = KreditRechner.berechneMonatsrate(immo);
        double gesamtkosten = KreditRechner.berechneGesamtkosten(immo);
        double gesamtzinsen = KreditRechner.berechneGesamtzinsen(immo);
        double nebenkosten  = KreditRechner.berechneNebenkosten(kaufpreis);
        double effektivzins = KreditRechner.getEffektivzins(immo);

        System.out.println("\n============= ERGEBNIS =============");
        System.out.printf("Kaufpreis:         %,.0f EUR%n", kaufpreis);
        System.out.printf("Eigenkapital:      %,.0f EUR%n", eigenkapital);
        System.out.printf("Kreditbetrag:      %,.0f EUR%n", immo.getKreditbetrag());
        System.out.printf("Auslauf:           %.1f%%%n", immo.getAuslauf());
        System.out.printf("Effektivzins:      %.2f%%%n", effektivzins);
        System.out.printf("Zinsbindung:       %d Jahre%n", zinsbindung);
        System.out.println("------------------------------------");
        System.out.printf("Monatliche Rate:   %,.2f EUR%n", monatsrate);
        System.out.printf("Gesamtkosten:      %,.0f EUR%n", gesamtkosten);
        System.out.printf("Davon Zinsen:      %,.0f EUR%n", gesamtzinsen);
        System.out.println("------------------------------------");
        System.out.printf("Nebenkosten Berlin:%n");
        System.out.printf("  Grunderwerbsteuer (6%%): %,.0f EUR%n", kaufpreis * 0.06);
        System.out.printf("  Notar + Grundbuch (2%%): %,.0f EUR%n", kaufpreis * 0.02);
        System.out.printf("  Makler (~3.57%%):        %,.0f EUR%n", kaufpreis * 0.0357);
        System.out.printf("  Gesamt Nebenkosten:     %,.0f EUR%n", nebenkosten);

        if (immo.getAuslauf() > 80) {
            System.out.println("\n[UPOZORENJE] Eigenkapital je ispod 20%!");
            System.out.println("Sparkasse moze odbiti kredit ili dati losije kamate.");
            System.out.println("Preporuka: dodaj jos eigenkapitala.");
        }

        System.out.println("====================================");
        scanner.close();
    }
}
