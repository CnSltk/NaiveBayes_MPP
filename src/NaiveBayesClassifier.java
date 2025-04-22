import java.util.*;

public class NaiveBayesClassifier {
    private boolean applySmoothingAll;
    private List<Map<String, Integer>> attributeCounts;
    private Map<String, Integer> classCounts;
    private Map<String, Double> classProbabilities;
    private List<Map<String, Map<String, Double>>> conditionalProbabilities;
    private Set<String> classes;
    private int totalSamples;

    public NaiveBayesClassifier(List<String[]> trainDataset, boolean applySmoothingAll) {
        this.applySmoothingAll = applySmoothingAll;
        this.classCounts = new HashMap<>();
        this.classProbabilities = new HashMap<>();
        this.conditionalProbabilities = new ArrayList<>();
        this.attributeCounts = new ArrayList<>();
        this.classes = new HashSet<>();
        train(trainDataset);
    }
    private void train(List<String[]> data) {
        totalSamples = data.size();
        int attributeCount = data.get(0).length - 1;
        for (int i = 0; i < attributeCount; i++) {
            attributeCounts.add(new HashMap<>());
            conditionalProbabilities.add(new HashMap<>());
        }
        for (String[] row : data) {
            String label = row[row.length - 1];
            classCounts.put(label, classCounts.getOrDefault(label, 0) + 1);
            classes.add(label);
            for (int i = 0; i < attributeCount; i++) {
                String key = row[i] + "|" + label;
                attributeCounts.get(i).put(key, attributeCounts.get(i).getOrDefault(key, 0) + 1);
            }}
        //class priors
        for (String label : classCounts.keySet()) {
            classProbabilities.put(label, classCounts.get(label) / (double) totalSamples);
        }
        //conditional probabilities
        for (int i = 0; i < attributeCount; i++) {
            Map<String, Map<String, Double>> attrMap = new HashMap<>();
            for (String attrValClass : attributeCounts.get(i).keySet()) {
                String[] parts = attrValClass.split("\\|");
                String attrVal = parts[0];
                String label = parts[1];
                int count = attributeCounts.get(i).get(attrValClass);
                int classCount = classCounts.get(label);
                double prob;
                if (applySmoothingAll || count == 0) {
                    prob = (count + 1.0) / (classCount + getUniqueValues(data, i).size());
                } else {
                    prob = (double) count / classCount;
                }
                attrMap.putIfAbsent(attrVal, new HashMap<>());
                attrMap.get(attrVal).put(label, prob);
            }
            conditionalProbabilities.set(i, attrMap);}}
    private Set<String> getUniqueValues(List<String[]> data, int col) {
        Set<String> uniqueVals = new HashSet<>();
        for (String[] row : data) {
            uniqueVals.add(row[col]);
        }
        return uniqueVals;
    }
    public String predict(String[] input) {
        Map<String, Double> posteriors = new HashMap<>();

        for (String label : classes) {
            double prob = classProbabilities.get(label);
            for (int i = 0; i < input.length; i++) {
                String attrVal = input[i];
                Map<String, Map<String, Double>> attrProbMap = conditionalProbabilities.get(i);
                Map<String, Double> labelMap = attrProbMap.get(attrVal);
                if (labelMap != null && labelMap.containsKey(label)) {
                    prob *= labelMap.get(label);
                } else {
                    prob *= 1.0 / (classCounts.get(label) + getUniqueValues(attrProbMap).size());
                }}
            posteriors.put(label, prob);
        }
        return posteriors.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();}
    private Set<String> getUniqueValues(Map<String, Map<String, Double>> map) {
        return map.keySet();
    }}