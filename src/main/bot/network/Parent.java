package main.bot.network;

public class Parent {
    public NuralNetwork network;
    public void setUp(boolean setUpVals, double[][][] weights, double[][] biases, int[] values){
        int[] numPerHiddenLayer = new int[values.length-2];
        for (int x = 0; x < values.length-2; x++){
            numPerHiddenLayer[x] = values[x+2];
        }
        network = new NuralNetwork();
        network.setVars(setUpVals, biases, weights, values[0], values[1], numPerHiddenLayer);
    }
}