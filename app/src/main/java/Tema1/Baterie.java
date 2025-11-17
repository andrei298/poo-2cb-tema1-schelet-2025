package Tema1;

public class Baterie extends ComponentaRetea {
    protected double capacitateMaxima;
    protected double energieStocata;

    public Baterie (String id, double capacitateMaxima) {
        super(id);
        this.capacitateMaxima = capacitateMaxima;
        this.energieStocata = 0;
    }

    public double incarca(double energieDisponibila) {
        if (energieStocata + energieDisponibila <= capacitateMaxima) {
            energieStocata = energieStocata + energieDisponibila;
            return 0;
        } else {
            double energieInitial1 = energieStocata;
            energieStocata = capacitateMaxima;
            return energieDisponibila - capacitateMaxima + energieInitial1;
        }
    }

    public double descarca(double energieCeruta) {
        if (energieCeruta <= energieStocata) {
            energieStocata = energieStocata - energieCeruta;
            return energieCeruta;
        } else {
            double energieInitial2 = energieStocata;
            energieStocata = 0;
            return energieInitial2;
        }
    }
}
