public class Robot {
    private String nom;
    private boolean allume = false;
    private int energie;

    public Robot(String nom, int energie) {
        this.nom = nom;
        this.energie = energie;
    }

    public void allumer() {
        allume = true;
    }

    public void eteindre() {
        allume = false;
    }

    public Bras getBras() {
        return new Bras();
    }

    class Bras {
        public void saisir(String objet) {
            if (allume && energie > 20) {
                System.out.println(nom + " saisit " + objet);
                energie -= 10;
            } else {
                System.out.println("Impossible de saisir : robot éteint ou énergie insuffisante");
            }
        }

        public void deposer(String objet) {
            if (allume) {
                System.out.println(nom + " dépose " + objet);
                energie -= 5;
            } else {
                System.out.println("Impossible de déposer : robot éteint");
            }
        }

        public void afficherEtat() {
            System.out.println("Robot : " + nom + " | Allumé : " + allume + " | Énergie : " + energie);
        }
    }

    public static void main(String[] args) {
        Robot robot = new Robot("Wili", 30);
        Bras bras = robot.getBras();

        bras.saisir("bouteille");
        robot.allumer();
        bras.saisir("bouteille");
        bras.afficherEtat();
        bras.deposer("bouteille");
        bras.afficherEtat();
        robot.eteindre();
        bras.deposer("bouteille");
    }
}