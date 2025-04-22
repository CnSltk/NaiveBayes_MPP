import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String[]> dataset = loadDataset();

        Collections.shuffle(dataset);
        List<String[]> trainSet = dataset.subList(0, 12);
        List<String[]> testSet = dataset.subList(12, 14);

        NaiveBayesClassifier classifier = new NaiveBayesClassifier(trainSet, true);
        Set<String> classLabels = new HashSet<>(Arrays.asList("yes", "no"));
        EvaluationMetrics evaluator = new EvaluationMetrics(classLabels);

        for (String[] row : testSet) {
            String[] features = Arrays.copyOf(row, row.length - 1);
            String actual = row[row.length - 1];
            String predicted = classifier.predict(features);
            evaluator.addPrediction(actual, predicted);
        }
        evaluator.printMetrics();
    }

    private static List<String[]> loadDataset() {
        List<String[]> data = new ArrayList<>();
        data.add(new String[]{"sunny", "hot", "high", "false", "no"});
        data.add(new String[]{"sunny", "hot", "high", "true", "no"});
        data.add(new String[]{"overcast", "hot", "high", "false", "yes"});
        data.add(new String[]{"rainy", "mild", "high", "false", "yes"});
        data.add(new String[]{"rainy", "cool", "normal", "false", "yes"});
        data.add(new String[]{"rainy", "cool", "normal", "true", "no"});
        data.add(new String[]{"overcast", "cool", "normal", "true", "yes"});
        data.add(new String[]{"sunny", "mild", "high", "false", "no"});
        data.add(new String[]{"sunny", "cool", "normal", "false", "yes"});
        data.add(new String[]{"rainy", "mild", "normal", "false", "yes"});
        data.add(new String[]{"sunny", "mild", "normal", "true", "yes"});
        data.add(new String[]{"overcast", "mild", "high", "true", "yes"});
        data.add(new String[]{"overcast", "hot", "normal", "false", "yes"});
        data.add(new String[]{"rainy", "mild", "high", "true", "no"});
        return data;
    }}
