package com.sensordata;

import org.junit.jupiter.api.Test;

public class SensorDataProcessorTest {

    @Test
    public void testCalculate_Branch1() {
        // Hits average > 10 && average < 50
        double[][][] data = {{{20}}};
        double[][] limit = {{0}};
        SensorDataProcessor processor = new SensorDataProcessor(data, limit);
        processor.calculate(1);
    }

    @Test
    public void testCalculate_Branch2() {
        // Hits Math.max(data, data2) > data
        double[][][] data = {{{-10}}};
        double[][] limit = {{0}};
        SensorDataProcessor processor = new SensorDataProcessor(data, limit);
        processor.calculate(-1);
    }

    @Test
    public void testCalculate_Branch3() {
        // Hits Math.pow(...) < Math.pow(...) && average(...) < data2 && (i+1)*(j+1) > 0
        double[][][] data = {{{10, -100}}};
        double[][] limit = {{0}};
        SensorDataProcessor processor = new SensorDataProcessor(data, limit);
        processor.calculate(-0.5);
    }

    @Test
    public void testCalculate_Branch3_FalseAverage() {
        // Hits Math.pow(...) < Math.pow(...) (True) && average(...) < data2 (False)
        double[][][] data = {{{-10}}};
        double[][] limit = {{0}};
        SensorDataProcessor processor = new SensorDataProcessor(data, limit);
        processor.calculate(0.5);
    }

    @Test
    public void testCalculate_Branch1_FalseAverageUpper() {
        // Hits average > 10 (True) && average < 50 (False)
        double[][][] data = {{{60}}};
        double[][] limit = {{0}};
        SensorDataProcessor processor = new SensorDataProcessor(data, limit);
        processor.calculate(1);
    }

    @Test
    public void testCalculate_NormalContinue() {
        // Normal execution path without breaking or hitting special conditions
        double[][][] data = {{{10}}};
        double[][] limit = {{0}};
        SensorDataProcessor processor = new SensorDataProcessor(data, limit);
        processor.calculate(1);
    }

    @Test
    public void testCalculate_Exception() {
        // Force an exception inside the try block to cover the catch block
        double[][][] data = {{{0}}};
        // This will cause an ArrayIndexOutOfBoundsException at limit[0][0] since limit has length 0
        double[][] limit = new double[0][0]; 
        SensorDataProcessor processor = new SensorDataProcessor(data, limit);
        processor.calculate(1);
    }
}
