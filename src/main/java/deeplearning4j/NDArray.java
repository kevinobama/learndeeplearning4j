package deeplearning4j;

import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.factory.Nd4j;

public class NDArray {
    public static void main(String[] args) {
        int nRows = 2;
        int nColumns = 3;
        // Create INDArray of zeros
        INDArray zeros = Nd4j.zeros(nRows, nColumns);
        System.out.println("### zeros ####");
        System.out.println(zeros);
        // Create one of all ones
        INDArray ones = Nd4j.ones(nRows, nColumns);
        System.out.println("### ones ####");
        System.out.println(ones);
        //hstack
        INDArray hstack = Nd4j.hstack(ones,zeros);
        System.out.println("### HSTACK ####");
        System.out.println(hstack);

    }
}
