package org.example;

import java.util.Random;

public class Krylov {

    private static final Random random = new Random();

    public static void solve(Matrix a){
        Vec y = getRandomY(a.getColumns());
        Vec[] vectors = new Vec[y.size()+1];
        vectors[0] = y;
        for (int i = 1; i < a.getColumns()+1; i++) {
            vectors[i] = a.multiply(vectors[i-1]);
        }

        int n = a.getColumns();
        double[] c = new double[a.getColumns()+1];
        for (int i = 0; i < n+1;i++){
            Matrix concat = Matrix.concatVectors(vectors,i);
            double sign = ((n+i) % 2 == 0) ? 1.0 : -1.0;
            c[i] = concat.det() * sign;
        }

        for (int i = 0; i < c.length;i++){
            System.out.println(c[i] + "x^" + i);
        }

    }

    private static Vec getRandomY(int size){
        Vec yRand = new Vec(size);
        yRand.set(0,1);
        yRand.set(1,0);
        yRand.set(2,0);
        //Vec yRand = new Vec(size);
        //for (int i = 0; i < yRand.size();i++){
        //    yRand.set(i, random.nextDouble(-5,5));
        //}
        return yRand;
    }
}
