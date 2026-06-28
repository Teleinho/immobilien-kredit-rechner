package com.teodor.kreditrechner;

public class Immobilie {
    private double kaufpreis;
    private double eigenkapital;
    private int laufzeitJahre;
    private int zinsbindungJahre;

    public Immobilie(double kaufpreis, double eigenkapital, int laufzeitJahre, int zinsbindungJahre) {
        this.kaufpreis = kaufpreis;
        this.eigenkapital = eigenkapital;
        this.laufzeitJahre = laufzeitJahre;
        this.zinsbindungJahre = zinsbindungJahre;
    }

    public double getKaufpreis() { return kaufpreis; }
    public double getEigenkapital() { return eigenkapital; }
    public int getLaufzeitJahre() { return laufzeitJahre; }
    public int getZinsbindungJahre() { return  zinsbindungJahre; }

    public double getKreditbetrag() {
        return kaufpreis - eigenkapital;
    }

    public double getAuslauf() {
        return (getKreditbetrag() / kaufpreis)*100;
    }
}
