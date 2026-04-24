package com.sensordata;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SensorDataProcessor {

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
        int i, j, k;
        double[][][] data2 = new double[data.length][data[0].length][data[0][0].length];

        try (BufferedWriter out = new BufferedWriter(new FileWriter("RacingStatsData.txt"))) {
            for (i = 0; i < data.length; i++) {
                for (j = 0; j < data[0].length; j++) {

                    // Strategy 2: Average calculations outside the k-loop
                    // Strategy 1: Store in variable to avoid redundant computation
                    double avgData2 = average(data2[i][j]);
                    double avgData = average(data[i][j]);

                    for (k = 0; k < data[0][0].length; k++) {
                        data2[i][j][k] = data[i][j][k] / d - Math.pow(limit[i][j], 2.0);

                        // Strategy 4: Re-ordered logic assuming 'else if (data2 > data)' is most common
                        if (data2[i][j][k] > data[i][j][k]) {
                            break;
                        }
                        // Strategy 1 and 2: Use the pre-calculated average variables
                        else if (avgData2 > 10 && avgData2 < 50) {
                            break;
                        }
                        // Strategy 3: Simplified Math.max comparison
                        // Strategy 5: Simplified absolute value comparison without pow() because it is
                        // unnecessary
                        else if (Math.abs(data[i][j][k]) < Math.abs(data2[i][j][k])
                                && avgData < data2[i][j][k]
                                && (i + 1) * (j + 1) > 0) {
                            data2[i][j][k] *= 2;
                        } else {
                            continue;
                        }
                    }
                }
            }

            for (i = 0; i < data2.length; i++) {
                for (j = 0; j < data2[i].length; j++) {
                    out.write(data2[i][j] + "\t");
                }
            }
            out.close();
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file", e);
        }
        long endTime = System.nanoTime();
        System.out.println("calculate() completed in " + ((endTime - startTime) / 1_000_000) + " ms");
    }

}