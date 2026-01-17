package deeplearning4j;

import org.deeplearning4j.datasets.iterator.utilty.ListDataSetIterator;
import org.deeplearning4j.nn.conf.MultiLayerConfiguration;
import org.deeplearning4j.nn.conf.NeuralNetConfiguration;
import org.deeplearning4j.nn.conf.layers.DenseLayer;
import org.deeplearning4j.nn.conf.layers.OutputLayer;
import org.deeplearning4j.nn.multilayer.MultiLayerNetwork;
import org.deeplearning4j.optimize.listeners.ScoreIterationListener;
import org.nd4j.linalg.activations.Activation;
import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.dataset.DataSet;
//import org.nd4j.linalg.dataset.api.iterator.ListDataSetIterator;
import org.nd4j.linalg.factory.Nd4j;
import org.nd4j.linalg.learning.config.Adam;
import org.nd4j.linalg.lossfunctions.LossFunctions;

import java.util.Arrays;

public class XorDl4jHelloWorld {
    public static void main(String[] args) {
        // XOR input (4 examples, 2 features)
        INDArray input = Nd4j.create(new double[][] {
                {0, 0},
                {0, 1},
                {1, 0},
                {1, 1}
        });

        // XOR labels (4 examples, 1 output)
        INDArray labels = Nd4j.create(new double[][] {
                {0},
                {1},
                {1},
                {0}
        });

        DataSet ds = new DataSet(input, labels);
        ListDataSetIterator<DataSet> iterator = new ListDataSetIterator<>(ds.asList(), 4);

        int seed = 123;
        int numInputs = 2;
        int numHidden = 4;
        int numOutputs = 1;
        double learningRate = 0.1;

        MultiLayerConfiguration conf = new NeuralNetConfiguration.Builder()
                .seed(seed)
                .updater(new Adam(learningRate))
                .list()
                .layer(0, new DenseLayer.Builder()
                        .nIn(numInputs)
                        .nOut(numHidden)
                        .activation(Activation.TANH)
                        .build())
                .layer(1, new OutputLayer.Builder(LossFunctions.LossFunction.XENT)
                        .nIn(numHidden)
                        .nOut(numOutputs)
                        .activation(Activation.SIGMOID) // output between 0-1
                        .build())
                .build();

        MultiLayerNetwork model = new MultiLayerNetwork(conf);
        model.init();
        model.setListeners(new ScoreIterationListener(100)); // print score every 100 iterations

        int nEpochs = 5000;
        for (int i = 0; i < nEpochs; i++) {
            iterator.reset();
            model.fit(iterator);
        }

        // Evaluate by printing predictions
        INDArray output = model.output(input);
        System.out.println("Input\t\tActual\tPredicted");
        for (int i = 0; i < input.rows(); i++) {
            double a = input.getDouble(i, 0);
            double b = input.getDouble(i, 1);
            double actual = labels.getDouble(i, 0);
            double pred = output.getDouble(i, 0);
            System.out.printf("%d %d\t\t%.0f\t%.4f (rounded=%d)%n",
                    (int)a, (int)b, actual, pred, (int)Math.round(pred));
        }
    }
}

