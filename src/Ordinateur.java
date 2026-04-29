public final class Ordinateur {
    private final String marque;
    private final String processeur;
    private final int ramGo;
    private final int stockageGo;
    private final boolean ssd;
    private final String carteGraphique;
    private final double prixEuros;

    private Ordinateur(Builder builder) {
        this.marque = builder.marque;
        this.processeur = builder.processeur;
        this.ramGo = builder.ramGo;
        this.stockageGo = builder.stockageGo;
        this.ssd = builder.ssd;
        this.carteGraphique = builder.carteGraphique;
        this.prixEuros = builder.prixEuros;
    }

    public String getMarque() {
        return marque;
    }
    public String getProcesseur() {
        return processeur;
    }
    public int getRamGo() {
        return ramGo;
    }
    public int getStockageGo() {
        return stockageGo;
    }
    public boolean isSsd() {
        return ssd;
    }
    public String getCarteGraphique() {
        return carteGraphique;
    }
    public double getPrixEuros() {
        return prixEuros;
    }

    @Override
    public String toString() {
        return "Ordinateur{" +
                "marque='" + marque + '\'' +
                ", processeur='" + processeur + '\'' +
                ", ramGo=" + ramGo +
                ", stockageGo=" + stockageGo +
                ", ssd=" + ssd +
                ", carteGraphique='" + carteGraphique + '\'' +
                ", prixEuros=" + prixEuros +
                '}';
    }

    public static class Builder {
        private final String marque;
        private final String processeur;
        private final int ramGo;
        private int stockageGo = 256;
        private boolean ssd = true;
        private String carteGraphique = "Integree";
        private double prixEuros = 0.0;

        public Builder(String marque, String processeur, int ramGo) {
            this.marque = marque;
            this.processeur = processeur;
            this.ramGo = ramGo;
        }

        public Builder stockageGo(int stockageGo) {
            this.stockageGo = stockageGo;
            return this;
        }

        public Builder ssd(boolean ssd) {
            this.ssd = ssd;
            return this;
        }

        public Builder carteGraphique(String carteGraphique) {
            this.carteGraphique = carteGraphique;
            return this;
        }

        public Builder prixEuros(double prixEuros) {
            this.prixEuros = prixEuros;
            return this;
        }

        public Ordinateur build() {
            if (ramGo < 4) {
                throw new IllegalArgumentException("La RAM doit être au minimum à 4 Go.");
            }
            return new Ordinateur(this);
        }
    }

    public static void main(String[] args) {
        Ordinateur pc1 = new Builder("Dell", "Intel i5", 8)
                .stockageGo(512)
                .prixEuros(799.99)
                .build();

        Ordinateur pc2 = new Builder("Apple", "M2", 16)
                .stockageGo(1024)
                .ssd(true)
                .carteGraphique("Apple GPU 10 coeurs")
                .prixEuros(1499.00)
                .build();

        Ordinateur pc3 = new Builder("Asus", "AMD Ryzen 5", 4)
                .ssd(false)
                .prixEuros(499.00)
                .build();

        System.out.println(pc1);
        System.out.println(pc2);
        System.out.println(pc3);
    }
}
