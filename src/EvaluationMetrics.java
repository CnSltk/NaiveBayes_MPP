import java.util.*;
public class EvaluationMetrics {
    private Set<String> classes;
    private Map<String, Integer> tp = new HashMap<>();
    private Map<String, Integer> fp = new HashMap<>();
    private Map<String, Integer> fn = new HashMap<>();
    private int correct = 0;
    private int total = 0;
    public EvaluationMetrics(Set<String> classes) {
        this.classes = classes;
        for (String label : classes) {
            tp.put(label, 0);
            fp.put(label, 0);
            fn.put(label, 0);
        }}
    public void addPrediction(String actual, String predicted) {
        total++;
        if (actual.equals(predicted)) {
            correct++;
            tp.put(actual, tp.get(actual) + 1);
        } else {
            fp.put(predicted, fp.getOrDefault(predicted, 0) + 1);
            fn.put(actual, fn.getOrDefault(actual, 0) + 1);
        }}
    public void printMetrics() {
        System.out.println("Accuracy: " + ((double) correct / total));

        for (String label : classes) {
            int truePos = tp.get(label);
            int falsePos = fp.get(label);
            int falseNeg = fn.get(label);

            double precision = truePos + falsePos == 0 ? 0 : (double) truePos / (truePos + falsePos);
            double recall = truePos + falseNeg == 0 ? 0 : (double) truePos / (truePos + falseNeg);
            double f1 = precision + recall == 0 ? 0 : 2 * precision * recall / (precision + recall);

            System.out.println("\nClass: " + label);
            System.out.println("Precision: " + precision);
            System.out.println("Recall: " + recall);
            System.out.println("F1-Score: " + f1);
        }}}