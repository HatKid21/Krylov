package org.example;

public class Vec {

    private final double[] data;
    private final int size;

    public Vec(int size){
        data = new double[size];
        this.size = size;
    }

    public void set(int ind, double val){
        data[ind] = val;
    }

    public double get(int ind){
        return data[ind];
    }

    public int size(){
        return size;
    }

}
