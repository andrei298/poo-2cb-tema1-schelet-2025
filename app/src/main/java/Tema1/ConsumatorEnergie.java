package Tema1;

abstract class ConsumatorEnergie extends ComponentaRetea {
    protected double cerereEnergie;
    protected int prioritate;
    protected  boolean esteAlimentat;

    public ConsumatorEnergie (String id, double cerereEnergie) {
        super(id);
        this.cerereEnergie = cerereEnergie;
    }

    public double getCerereCurenta() {
        if (esteAlimentat) return cerereEnergie;
        return 0;
    }

    public void cupleazaLaRetea() {
        esteAlimentat = true;
    }

    public void decupleazaDeLaRetea() {
        esteAlimentat = false;
    }
}
