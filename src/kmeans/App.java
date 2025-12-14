package kmeans;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

/*
  Small driver for the project.
  - Reads dataset.txt (lines: "x, y")
  - Runs K-Means with M clusters
  - Writes centroids.txt and cluster_i.txt
  - Prints total dispersion (WCSS)
*/
public class App {

    // Entry point. Accepts:
    //   args[0] = M (clusters), optional, defaults to 9
    //   args[1] = base directory (where dataset.txt lives), optional, defaults to "."
    public static void main(String[] args) {
        int M = 9;
        if (args.length > 0) {
            try { M = Integer.parseInt(args[0]); } catch (NumberFormatException ignored) {}
        }

        Path baseDir = Paths.get(".").toAbsolutePath().normalize();
        if (args.length > 1) {
            baseDir = Paths.get(args[1]).toAbsolutePath().normalize();
        }

        System.out.println("M = " + M);
        System.out.println("Base dir = " + baseDir);

        // Read input data
        Path datasetPath = baseDir.resolve("dataset.txt");
        double[][] data;
        try {
            data = loadDataset(datasetPath);
        } catch (IOException e) {
            System.err.println("Could not read " + datasetPath);
            e.printStackTrace();
            return;
        }

        // Train K-Means
        KMeans km = new KMeans(data, M);
        km.fit();

        // Save outputs (centroids + clusters)
        try {
            km.writeOutputs(baseDir);
        } catch (IOException e) {
            System.err.println("Failed to write outputs to " + baseDir);
            e.printStackTrace();
        }

        // Compute and print WCSS
        double wcss = Dispersion.wcss(data, km.getLabels(), km.getCentroids());
        System.out.println("Dispersion (WCSS) = " + wcss);
    }

    // Loads "x, y" data from a text file into a double[N][2] array.
    private static double[][] loadDataset(Path path) throws IOException {
        ArrayList<double[]> rows = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                // accept spaces around the comma
                String[] parts = line.split("\\s*,\\s*");
                if (parts.length < 2) continue;

                double x = Double.parseDouble(parts[0]);
                double y = Double.parseDouble(parts[1]);
                rows.add(new double[]{x, y});
            }
        }
        double[][] out = new double[rows.size()][2];
        for (int i = 0; i < rows.size(); i++) out[i] = rows.get(i);
        return out;
    }
}
