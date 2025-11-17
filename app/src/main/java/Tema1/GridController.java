package Tema1;
import java.util.ArrayList;

public class GridController {
    private ArrayList<ProducatorEnergie> producatori = new ArrayList<>();
    private ArrayList<ConsumatorEnergie> consumatori = new ArrayList<>();
    private ArrayList<Baterie> baterii = new ArrayList<>();
    private boolean esteInBlackout = false;

    public boolean getesteInBlackout() {
        return esteInBlackout;
    }

    public ArrayList<ProducatorEnergie> getProducatori () {
        return producatori;
    }

    public ArrayList<ConsumatorEnergie> getConsumatori () {
        return consumatori;
    }

    public ArrayList<Baterie> getBaterii () {
        return baterii;
    }

    public GridController() {
    }

    public void adaugaPanouSolar(PanouSolar panou) {
        producatori.add(panou);
    }

    public void adaugaTurbinaEoliana(TurbinaEoliana turbina) {
        producatori.add(turbina);
    }

    public void adaugaReactorNuclear(ReactorNuclear reactor) {
        producatori.add(reactor);
    }

    public void adaugaSistemSuportViata (SistemSuportViata sistemsv) {
        consumatori.add(sistemsv);
    }

    public void adaugaLaboratorStiintific(LaboratorStiintific laborator) {
        consumatori.add(laborator);
    }

    public void adaugaSistemIluminat(SistemIluminat sistemi) {
        consumatori.add(sistemi);
    }

    public void adaugaBaterie(Baterie baterie) {
        baterii.add(baterie);
    }

    public void simuleazaTick(double factorSoare, double factorVant) {
        for (ConsumatorEnergie c : consumatori) {
            c.cupleazaLaRetea();
        }

        double productieTotala = 0;
        for (ProducatorEnergie p : producatori) {
            if (p.statusOperational) {
                if (p instanceof PanouSolar)
                    productieTotala = productieTotala + p.calculeazaProductie(factorSoare);
                else if (p instanceof TurbinaEoliana)
                    productieTotala = productieTotala + p.calculeazaProductie(factorVant);
                else if (p instanceof ReactorNuclear)
                    productieTotala = productieTotala + p.calculeazaProductie(factorVant);
            }
        }

        double cerereTotala = 0;
        for (ConsumatorEnergie c : consumatori) {
            cerereTotala = cerereTotala + c.getCerereCurenta();
        }

        double delta = productieTotala - cerereTotala;

        if (delta > 0) {
            for (Baterie b : baterii)
                if (delta != 0)
                    delta = b.incarca(delta);
        } else if (delta < 0) {
            double deficit = -delta;
            for (Baterie b : baterii)
                if (deficit != 0)
                    deficit = deficit - b.descarca(deficit);

            if (deficit > 0) {
                consumatori.sort((c1, c2) -> c2.prioritate - c1.prioritate);
                for (ConsumatorEnergie c : consumatori)
                    if (deficit > 0 && c.prioritate > 1) {
                        c.decupleazaDeLaRetea();
                        deficit = deficit - c.cerereEnergie;
                    }
            }

            if (deficit > 0)
                esteInBlackout = true;
        }
    }
}
