package bowling;

public class Tour {

    public int numero;
    protected int quillesAbattuesLancer1 = 0;
    protected int quillesAbattuesLancer2 = 0;
    public int boulesLancees = 0;

    protected Tour suivant;

    protected Tour() {
    }

    public Tour(int numero, Tour suivant) {
        if (numero < 1 || numero > 9) {
            throw new IllegalArgumentException("les tours sont compris de 1 à 9");
        }
        if (suivant == null) {
            throw new IllegalArgumentException("les tours doivent avoir un tour suivant");
        } else {
            this.numero = numero;
            this.suivant = suivant;
        }
    }

    public int getBoulesLancees() {
        return boulesLancees;
    }

    public int getNumero() {
        return numero;
    }

    public void enregistreLancer(int nombreDeQuillesAbattues) {
        if (nombreDeQuillesAbattues < 0) {
            throw new IllegalArgumentException("le nombre de quille abattue ne peut pas être négatif");
        }
        if ((nombreDeQuillesAbattues + quillesAbattuesLancer1) > 10) {
            throw new IllegalArgumentException("il y a maximum 10 points dans un tour");
        }
        if (boulesLancees > 1) {
            throw new IllegalArgumentException("on ne peut pas lancer plus d'une boule en même temps");
        }
        boulesLancees++;
        if (boulesLancees == 1) {
            quillesAbattuesLancer1 = nombreDeQuillesAbattues;
        } else if (boulesLancees == 2) {
            quillesAbattuesLancer2 = nombreDeQuillesAbattues;
        }

    }

    public boolean estTermine() {
        return estUnStrike() || boulesLancees == 2;
    }

    public boolean estUnStrike() {
        if (quillesAbattuesLancer1 == 10) {
            return true;
        }
        return false;
    }

    public boolean estUnSpare() {
        if (quillesAbattuesLancer1 + quillesAbattuesLancer2 == 10) {
            return true;
        }
        return false;
    }

    public int bonusPourStrike() {
        if (estUnStrike()) {
            return quillesAbattuesLancer1 + suivant.bonusPourSpare();
        } else {
            return quillesAbattuesLancer1 + quillesAbattuesLancer2;
        }
    }

    public int bonusPourSpare() {
        return quillesAbattuesLancer1;
    }

    public int scoreCumule() {
        int scoreDuTour;
        if (estUnStrike()) {
            scoreDuTour = 10 + suivant.bonusPourStrike();
        }
        if (estUnSpare()) {
            scoreDuTour = 10 + suivant.bonusPourSpare();
        } else {
            scoreDuTour = quillesAbattuesLancer1 + quillesAbattuesLancer2;
        }
        return scoreDuTour + suivant.scoreCumule();
    }

    public Tour getSuivant() {
        return suivant;
    }

    @Override
    public String toString() {
        return "Tour# " + numero + ", premier Lancer: " + quillesAbattuesLancer1 + ", secondLancer: "
                + quillesAbattuesLancer2;
    }
}
