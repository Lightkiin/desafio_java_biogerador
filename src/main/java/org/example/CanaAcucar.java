package org.example;
import java.util.Random;

public class CanaAcucar extends Biocombustivel {

    public CanaAcucar(float quilogramas) {
        super(quilogramas);
    }

    @Override
    public float processar() {
        Random rand = new Random();
        int n = rand.nextInt(3) + 1;
        return quilogramas * 3.5f * n;
    }
}


