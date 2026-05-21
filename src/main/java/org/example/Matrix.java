package org.example;


public class Matrix {

    private final int rows;
    private final int columns;

    private final double[][] data;

    public Matrix(int rows, int columns){
        data = new double[rows][columns];
        this.rows = rows;
        this.columns = columns;
    }

    public void set(int i , int j, double val){
        data[i][j] = val;
    }

    public Vec multiply(Vec x){
        if (x.size() != columns){
            return null;
        }
        Vec result = new Vec(columns);
        for (int i = 0; i < rows; i++) {
            double sum = 0;
            for (int j = 0; j < columns; j++) {
                sum += data[i][j] * x.get(j);
            }
            result.set(i,sum);
        }
        return result;
    }

    public static Matrix concatVectors(Vec[] vectors, int indSkip){
        int numRows = vectors[0].size();
        int numCols = vectors.length - 1;
        Matrix result = new Matrix(numRows, numCols);

        int targetCol = 0;

        for (int j = 0; j < vectors.length; j++) {
            if (j == indSkip) {
                continue;
            }

            for (int i = 0; i < numRows; i++) {
                result.set(i, targetCol, vectors[j].get(i));
            }

            targetCol++;
        }
        return result;
    }

    public double det(){
        if (this.rows != this.columns){
            throw new IllegalStateException("Square matrix only");
        }

        int n = this.rows;

        double[][] mat = new double[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(this.data[i], 0, mat[i], 0, n);
        }

        double det = 1.0;

        for (int k = 0; k < rows-1;k++) {
            double maxVal = Math.abs(mat[k][k]);
            int maxRow = k;
            for (int i = k + 1; i < rows; i++) {
                if (Math.abs(mat[i][k]) > maxVal) {
                    maxRow = i;
                    maxVal = Math.abs(mat[i][k]);
                }
            }
            if (maxRow != k) {
                for (int j = 0; j < columns; j++) {
                    double temp = mat[k][j];
                    mat[k][j] = mat[maxRow][j];
                    mat[maxRow][j] = temp;
                }
                det *= -1;
            }

            if (Math.abs(mat[k][k]) < 1e-12) {
                return 0.0;
            }

            for (int i = k + 1; i < rows; i++) {
                double factor = mat[i][k] / mat[k][k];
                for (int j = k + 1; j < columns; j++) {
                    mat[i][j] -= factor * mat[k][j];
                }
            }
            det *= mat[k][k];

        }
        det *= mat[n-1][n-1];
        return det;
    }

    public int getRows(){
        return rows;
    }

    public int getColumns(){
        return columns;
    }


}
