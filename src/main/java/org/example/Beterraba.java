package org.example;

import java.util.Random;

public class Beterraba extends Biocombustivel {

    public Beterraba(float quilogramas) {
        super(quilogramas);
    }

    @Override
    public float processar() {
        Random rand = new Random();
        int n = rand.nextInt(3) + 1;
        return (quilogramas * 1.2f * n) + 1000;
    }
}

