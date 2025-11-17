package Tema1;

abstract class ProducatorEnergie extends ComponentaRetea {
    public ProducatorEnergie (String id) {
        super(id);
    }
    public abstract double calculeazaProductie(double factorExtern);
    public abstract double getPutere();
}
