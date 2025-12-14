package kmeans;

/*
  Simple helper for Within-Cluster Sum of Squares (WCSS).
  WCSS = sum over all points of squared distance to their assigned centroid.
*/
public class Dispersion {

    // Returns total WCSS for the given data, labels, and centroids.
    public static double wcss(double[][] X, int[] label, double[][] mu) {
        double total = 0.0;
        for (int i = 0; i < X.length; i++) {
            int c = label[i];
            double dx = X[i][0] - mu[c][0];
            double dy = X[i][1] - mu[c][1];
            total += dx * dx + dy * dy;
        }
        return total;
    }
}
