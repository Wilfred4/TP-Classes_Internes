import java.util.*;

@FunctionalInterface
interface ClickListener {
    void onClick(int x, int y);
}

@FunctionalInterface
interface KeyListener {
    void onKeyPress(char touche);
}

@FunctionalInterface
interface HoverListener {
    void onHover(boolean entre);
}

class Bouton {
    private String label;
    private List<ClickListener> clickListeners = new ArrayList<>();
    private List<KeyListener> keyListeners = new ArrayList<>();
    private List<HoverListener> hoverListeners = new ArrayList<>();

    public Bouton(String label) {

        this.label = label;
    }

    public void addClickListener(ClickListener listener) {

        clickListeners.add(listener);
    }

    public void addKeyListener(KeyListener listener) {

        keyListeners.add(listener);
    }

    public void addHoverListener(HoverListener listener) {

        hoverListeners.add(listener);
    }

    public void simulerClic(int x, int y) {
        for (ClickListener l : clickListeners) {
            l.onClick(x, y);
        }
    }

    public void simulerTouche(char c) {
        for (KeyListener l : keyListeners) {
            l.onKeyPress(c);
        }
    }

    public void simulerSurvol(boolean entre) {
        for (HoverListener l : hoverListeners) {
            l.onHover(entre);
        }
    }
}

public class SystemeEvenements {
    public static void mainLambda(String[] args) {
        Bouton btn = new Bouton("Valider");
        final int[] compteur = {0};
        final String voyelles = "aeiouAEIOU";

        btn.addClickListener(new ClickListener() {
            @Override
            public void onClick(int x, int y) {
                System.out.println("Clic sur [" + x + ", " + y + "]");
            }
        });

        btn.addClickListener(new ClickListener() {
            @Override
            public void onClick(int x, int y) {
                compteur[0]++;
                System.out.println("Nombre de clics : " + compteur[0]);
            }
        });

        btn.addKeyListener(new KeyListener() {
            @Override
            public void onKeyPress(char touche) {
                if (voyelles.indexOf(touche) >= 0) {
                    System.out.println("'" + touche + "' est une voyelle");
                } else {
                    System.out.println("'" + touche + "' est une consonne");
                }
            }
        });

        btn.addHoverListener(new HoverListener() {
            @Override
            public void onHover(boolean entre) {
                if (entre) {
                    System.out.println("Info-bulle : Cliquez pour valider le formulaire");
                } else {
                    System.out.println("Info-bulle masquée");
                }
            }
        });

        System.out.println("Survol");
        btn.simulerSurvol(true);
        btn.simulerSurvol(false);

        System.out.println("\nClics");
        btn.simulerClic(100, 200);
        btn.simulerClic(150, 210);

        System.out.println("\nouches");
        btn.simulerTouche('a');
        btn.simulerTouche('b');
        btn.simulerTouche('E');
        btn.simulerTouche('z');
    }

    public static void main(String[] args) {
        Bouton btn = new Bouton("Valider");
        final int[] compteur = {0};

        btn.addClickListener(new ClickListener() {
            @Override
            public void onClick(int x, int y) {
                System.out.println("Clic sur [" + x + ", " + y + "]");
            }
        });

        btn.addClickListener(new ClickListener() {
            @Override
            public void onClick(int x, int y) {
                compteur[0]++;
                System.out.println("Nombre de clics : " + compteur[0]);
            }
        });

        btn.addKeyListener(new KeyListener() {
            private static final String VOYELLES = "aeiouAEIOU";
            @Override
            public void onKeyPress(char touche) {
                if (VOYELLES.indexOf(touche) >= 0) {
                    System.out.println("'" + touche + "' est une voyelle");
                } else {
                    System.out.println("'" + touche + "' est une consonne");
                }
            }
        });

        btn.addHoverListener(new HoverListener() {
            @Override
            public void onHover(boolean entre) {
                if (entre) {
                    System.out.println("Info-bulle : Cliquez pour valider le formulaire");
                } else {
                    System.out.println("Info-bulle masquée");
                }
            }
        });

        System.out.println("Survol");
        btn.simulerSurvol(true);
        btn.simulerSurvol(false);

        System.out.println("\nClics");
        btn.simulerClic(100, 200);
        btn.simulerClic(150, 210);

        System.out.println("\nTouches");
        btn.simulerTouche('a');
        btn.simulerTouche('b');
        btn.simulerTouche('E');
        btn.simulerTouche('z');
    }
}
