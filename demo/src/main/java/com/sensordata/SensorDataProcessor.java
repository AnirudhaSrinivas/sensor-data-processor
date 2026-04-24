package com.sensordata;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class SensorDataProcessor{

    // Senson data and limits.
    public double[][][] data;
    public double[][] limit;

    // constructor
    public SensorDataProcessor(double[][][] data, double[][] limit) {
        this.data = data;
        this.limit = limit;
    }

    // calculates average of sensor data
    private double average(double[] array) {
        int i = 0;
        double val = 0;
        for (i = 0; i < array.length; i++) {
            val += array[i];
        }

        return val / array.length;
    }

    // calculate data
    public void calculate(double d) {

        long startTime = System.nanoTime();

        int i, j, k = 0;
        double[][][] data2 = new double[data.length][data[0].length][data[0][0].length];

        BufferedWriter out;

        // Write racing stats data into a file
        try {
            out = new BufferedWriter(new FileWriter("RacingStatsData.txt"));

            for (i = 0; i < data.length; i++) {
                for (j = 0; j < data[0].length; j++) {
                    double limitPow = limit[i][j] * limit[i][j];
                    double avgData = average(data[i][j]);
                    double sumData2 = 0.0;
                    int kLength = data[0][0].length;
                    
                    // Pre-calculate sum bounds to avoid division inside the inner loop
                    double lowerSumBound = 10.0 * kLength;
                    double upperSumBound = 50.0 * kLength;

                    for (k = 0; k < kLength; k++) {
                        double val = data[i][j][k];
                        double val2 = val / d - limitPow;
                        data2[i][j][k] = val2;
                        sumData2 += val2;

                        if (sumData2 > lowerSumBound && sumData2 < upperSumBound) {
                            break;
                        } else if (val2 > val) {
                            break;
                        } else if (Math.abs(val) < Math.abs(val2)
                                && avgData < val2 && (i + 1) * (j + 1) > 0) {
                            data2[i][j][k] *= 2;
                            sumData2 += val2;
                        }
                    }
                }
            }

            for (i = 0; i < data2.length; i++) {
                for (j = 0; j < data2[0].length; j++) {
                    out.write(data2[i][j] + "\t");
                }
            }

            out.close();

            long endTime = System.nanoTime();
            long elapsedMs = (endTime - startTime) / 1_000_000;
            System.out.println("calculate() completed in " + elapsedMs + " ms");

        } catch (Exception e) {
            System.out.println("Error= " + e);
            long endTime = System.nanoTime();
            long elapsedMs = (endTime - startTime) / 1_000_000;
            System.out.println("calculate() failed after " + elapsedMs + " ms");
        }
    }
    
}