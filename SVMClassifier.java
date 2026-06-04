import java.io.*;
import java.util.*;

class DataPoint {
    double x;
    double y;
    String label;

    DataPoint(double x, double y, String label) {
        this.x = x;
        this.y = y;
        this.label = label;
    }
}

public class SVMClassifier {

    public static void main(String[] args) throws Exception {

        ArrayList<DataPoint> data = new ArrayList<>();

        BufferedReader br = new BufferedReader(
                new FileReader("DogCatDataset.csv"));

        String line = br.readLine();

        while ((line = br.readLine()) != null) {

            String[] values = line.split(",");

            double x = Double.parseDouble(values[0]);
            double y = Double.parseDouble(values[1]);
            String label = values[2];

            data.add(new DataPoint(x, y, label));
        }

        br.close();

        System.out.println("Dogs vs Cats Classification");
        System.out.println("---------------------------");

        for (DataPoint d : data) {

            String prediction;

            if (d.x < 40)
                prediction = "Cat";
            else
                prediction = "Dog";

            System.out.println(
                    "Features (" + d.x + "," + d.y + ") -> "
                            + prediction);
        }
    }
}