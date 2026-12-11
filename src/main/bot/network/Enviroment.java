package main.bot.network;

import main.random.RandomUtil;

import java.util.ArrayList;
import java.util.Arrays;

public class Enviroment{
    Parent[] parents;
    public int generation;
    int childPerParent;
    Parent[] temParents;

    public Enviroment(boolean setUpVars, int numParents, int numKids, double[][][][] weights, double[][][] biases, int generation, int numInputs, int numOutputs, int... numPerHiddenLayer){
        int[] data = new int[2+numPerHiddenLayer.length];
        data[0] = numInputs;
        data[1] = numOutputs;
        for (int x = 0; x < numPerHiddenLayer.length; x++){
            data[x+2] = numPerHiddenLayer[x];
        }
        this.parents = new Parent[numParents];
        if (setUpVars){
            for (int x = 0; x < numParents; x++){
            this.parents[x] = new Parent();
            this.parents[x].setUp(setUpVars, weights[x], biases[x], data);    
            }
        }
        else{
            for (int x = 0; x < numParents; x++){
                this.parents[x] = new Parent();
                this.parents[x].setUp(setUpVars, null, null, data);
            }
        }
        this.childPerParent = numKids;
        this.generation = generation;
        this.temParents = new Parent[numParents/numKids];

    }

    public Parent[] returnParents(){
        return this.parents;
    }

    private void killParents(){
        Arrays.sort(this.parents, (a, b) -> Integer.compare(b.network.score, a.network.score));
        for (int x = 0; x < this.temParents.length; x++){
            this.temParents[x] = this.parents[x];
        }
    }

    private void nextGeneration(){
        Specimin[] newChildren = new Specimin[this.childPerParent*temParents.length];
        Parent parent1 = null;
        Parent parent2 = null;
        int childIndex = 0;
        ArrayList<Parent> tempParents = new ArrayList<>(Arrays.asList(this.temParents));
        while (!tempParents.isEmpty()){
            parent1 = RandomUtil.choice1(tempParents);
            tempParents.remove(parent1);
            parent2 = RandomUtil.choice1(tempParents);
            tempParents.remove(parent2);
            for (int x = 0; x < this.childPerParent*2; x++){
                newChildren[childIndex] = new Specimin();
                newChildren[childIndex].run(parent1, parent2);
                childIndex++;
            }
        }
        this.parents = newChildren;
    }

    public void evolve(){
        killParents();
        nextGeneration();
        this.generation++;
    }

}