package com.teodor.kreditrechner;

public class KreditRechner {

    private static final double ZINS_5J  = 4.13;
    private static final double ZINS_10J = 4.01;
    private static final double ZINS_15J = 4.46;
    private static final double ZINS_20J = 4.08;

    public static double getEffektivzins(Immobilie immo) {
        double zins = switch (immo.getZinsbindungJahre()) {
            case 5  -> ZINS_5J;
            case 10 -> ZINS_10J;
            case 15 -> ZINS_15J;
            case 20 -> ZINS_20J;
            default -> ZINS_10J;
        };

        // wenn wenig Eigenkapital
        double auslauf = immo.getAuslauf();
        if (auslauf > 80) zins += 0.4;
        else if (auslauf > 70) zins += 0.2;

        return zins;
    }

    public static double berechneMonatsrate(Immobilie immo) {
        double kredit = immo.getKreditbetrag();
        double zins = getEffektivzins(immo);
        int monate = immo.getLaufzeitJahre() * 12;
        double r = zins / 100 / 12;

        return kredit * r * Math.pow(1 + r, monate) / (Math.pow(1 + r, monate) - 1);
    }

    public static double berechneGesamtkosten(Immobilie immo) {
        return berechneMonatsrate(immo) * immo.getLaufzeitJahre() * 12;
    }

    public static double berechneGesamtzinsen(Immobilie immo) {
        return berechneGesamtkosten(immo) - immo.getKreditbetrag();
    }

    public static double berechneNebenkosten(double kaufpreis) {
        double grunderwerbsteuer = kaufpreis * 0.06;
        double notar = kaufpreis * 0.02;
        double makler = kaufpreis * 0.0357;
        return grunderwerbsteuer + notar + makler;
    }
}