package org.example;
import java.util.Random;

public class Milho extends Biocombustivel {

    public Milho(float quilogramas) {
        super(quilogramas);
    }

    @Override
    public float processar() {
        Random rand = new Random();
        int n = rand.nextInt(3) + 1;
        return (quilogramas * n) + 1000;
    }
}


