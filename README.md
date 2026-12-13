# Naive Bayes Classifier from Scratch

A **Naive Bayes** classifier written in plain Java, with no ML libraries. It predicts whether to play outside based on the weather.

Made for the MPP course at PJATK.

## The dataset
The classic "Play Tennis" weather dataset (14 days):

| Outlook | Temperature | Humidity | Windy | Play? |
|---|---|---|---|---|
| sunny | hot | high | false | no |
| overcast | hot | high | false | yes |
| rainy | mild | high | false | yes |
| … | … | … | … | … |

## How it works
1. **Training:** counts how often each weather value shows up with "yes" and with "no".
2. **Prediction:** for a new day, multiplies those probabilities together and picks the more likely answer.
3. **Laplace smoothing:** adds 1 to every count, so an unseen value doesn't make the whole probability zero.

The data is shuffled, then split into 12 training rows and 2 test rows.

## Output
- Accuracy
- Precision, recall and F1-score for each class (`yes` / `no`)

## Run it
```bash
cd src
javac *.java
java Main
```
Results can change between runs because the data is shuffled.
