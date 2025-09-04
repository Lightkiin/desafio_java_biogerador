package org.example;
import java.util.Random;

public class Biocombustivel {
    protected float quilogramas;

    public Biocombustivel(float quilogramas) {
        this.quilogramas = quilogramas;
    }

    public Biocombustivel() {
        this.quilogramas = 1000;
    }

    public float getQuilogramas() {
        return quilogramas;
    }

    public void setQuilogramas(float quilogramas) {
        this.quilogramas = quilogramas;
    }

    public float processar() {
        Random rand = new Random();
        int n = rand.nextInt(3) + 1; // valor entre 1 e 3
        return quilogramas * n;
    }
}



