package org.example;

public class Main {
    static void main() {
        Matrix a = new Matrix(3,3);

        a.set(0,0,1); a.set(0,1,2); a.set(0,2,3);
        a.set(1,0,0); a.set(1,1,4); a.set(1,2,5);
        a.set(2,0,1); a.set(2,1,0); a.set(2,2,6);

        Krylov.solve(a);
    }
}
