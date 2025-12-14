package kmeans;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

/*
  Basic K-Means (2D) without external libs.
  - Squared Euclidean distance
  - Random init from data points
  - Re-seed empty clusters to a random point
*/
public class KMeans {
    private final double[][] X;   // data points: N x 2
    private final int N;
    private final int M;          // number of clusters
    private final int[] label;    // cluster id per point, 0..M-1
    private final double[][] mu;  // centroids: M x 2
    private final int maxIter = 300;
    private final Random rnd = new Random();

    // Keeps references only; does not copy the data array.
    public KMeans(double[][] data, int M) {
        this.X = data;
        this.N = data.length;
        this.M = M;
        this.label = new int[N];
        this.mu = new double[M][2];
    }

    // Runs K-Means until labels stop changing or a max iteration limit is hit.
    public void fit() {
        initCentroidsFromData();
        boolean changed;
        int it = 0;

        do {
            changed = assignStep();
            recompute();
            it++;
        } while (changed && it < maxIter);
    }

    // Picks M distinct points from X to use as initial centroids.
    private void initCentroidsFromData() {
        boolean[] used = new boolean[N];
        int picked = 0;
        while (picked < M) {
            int idx = rnd.nextInt(N);
            if (!used[idx]) {
                used[idx] = true;
                mu[picked][0] = X[idx][0];
                mu[picked][1] = X[idx][1];
                picked++;
            }
        }
    }

    // Assigns each point to the nearest centroid (by squared distance).
    // Returns true if any label changed in this pass.
    private boolean assignStep() {
        boolean changed = false;

        for (int i = 0; i < N; i++) {
            int best = -1;
            double bestD2 = Double.MAX_VALUE;
            double xi = X[i][0], yi = X[i][1];

            for (int c = 0; c < M; c++) {
                double dx = xi - mu[c][0];
                double dy = yi - mu[c][1];
                double d2 = dx * dx + dy * dy;
                if (d2 < bestD2) {
                    bestD2 = d2;
                    best = c;
                }
            }

            if (label[i] != best) {
                label[i] = best;
                changed = true;
            }
        }

        return changed;
    }

    // Recomputes centroids as the mean of points in each cluster.
    // If a cluster ends up empty, it gets re-seeded to a random point.
    private void recompute() {
        double[][] sum = new double[M][2];
        int[] cnt = new int[M];

        // accumulate sums
        for (int i = 0; i < N; i++) {
            int c = label[i];
            sum[c][0] += X[i][0];
            sum[c][1] += X[i][1];
            cnt[c]++;
        }

        // update means
        for (int c = 0; c < M; c++) {
            if (cnt[c] > 0) {
                mu[c][0] = sum[c][0] / cnt[c];
                mu[c][1] = sum[c][1] / cnt[c];
            } else {
                // empty cluster: pick a random point to keep the algorithm going
                int idx = rnd.nextInt(N);
                mu[c][0] = X[idx][0];
                mu[c][1] = X[idx][1];
            }
        }
    }

    // Writes centroids.txt and cluster_i.txt files under baseDir.
    public void writeOutputs(Path baseDir) throws IOException {
        // centroids
        try (BufferedWriter bw = Files.newBufferedWriter(baseDir.resolve("centroids.txt"))) {
            for (int c = 0; c < M; c++) {
                bw.write(mu[c][0] + ", " + mu[c][1]);
                bw.newLine();
            }
        }

        // clusters
        for (int c = 0; c < M; c++) {
            try (BufferedWriter bw = Files.newBufferedWriter(baseDir.resolve("cluster_" + c + ".txt"))) {
                for (int i = 0; i < N; i++) {
                    if (label[i] == c) {
                        bw.write(X[i][0] + ", " + X[i][1]);
                        bw.newLine();
                    }
                }
            }
        }
    }

    // Exposes the current labels (for dispersion calculation).
    public int[] getLabels() { return label; }

    // Exposes the current centroids (for dispersion calculation and plotting).
    public double[][] getCentroids() { return mu; }
}
