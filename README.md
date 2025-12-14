# K-Means Clustering Implementation (Java)

**University of Ioannina**  
Department of Computer Science & Engineering  
Course: Computational Intelligence  
Author: Athanasios Georvasilis  

---

## Description

This project implements the **K-Means clustering algorithm in Java**, developed entirely from scratch.  
It reads a 2D dataset, applies K-Means to group points into clusters, and outputs the results.  
A small Python script (`plot.py`) is also included to visualize the clusters and centroids.

---

## How to Run

### Compilation / Execution

```bash
# compile Java source files
javac src/kmeans/*.java

# run the program (example with 6 clusters)
java -cp src kmeans.App 6
```

`M` is the number of clusters. If not provided, it defaults to 9.

### Optional

```bash
# visualize clusters
python3 plot.py
```

---

## Folder Structure

```
src/kmeans/       → Java source files (App, KMeans, Dispersion)
dataset.txt       → input dataset (x, y coordinates)
plot.py           → Python script for visualization
figures/          → sample figures and clustering results
README.md         → project description
```

---

## Notes

* Developed and tested on **Ubuntu** using **OpenJDK 21**.  
* The program outputs `centroids.txt` and `cluster_*.txt` files after each run.  
* Temporary files can be ignored in version control (`.gitignore` recommended).  
* This project was completed as part of the **Computational Intelligence** laboratory at the **University of Ioannina**.

---

## License

This code is provided for educational and academic use within the University of Ioannina.
