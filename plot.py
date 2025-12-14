import os
import re
import matplotlib.pyplot as plt

def plot_points(file_path, color, label):
    with open(file_path, 'r') as file:
        data = file.read()

    matches = re.findall(r'(-?\d+\.\d+), (-?\d+\.\d+)', data)
    if not matches:
        return
    x_values, y_values = zip(*map(lambda match: (float(match[0]), float(match[1])), matches))
    plt.scatter(x_values, y_values, marker='+', color=color, label=label)

def plot_centroids(file_path, color, label):
    with open(file_path, 'r') as file:
        data = file.read()

    matches = re.findall(r'(-?\d+\.\d+), (-?\d+\.\d+)', data)
    if not matches:
        return
    x_values, y_values = zip(*map(lambda match: (float(match[0]), float(match[1])), matches))
    plt.scatter(x_values, y_values, marker='*', color=color, s=35, label=label)

# Assuming cluster files are in the same directory
cluster_dir = './'

# Automatically detect cluster files
cluster_files = sorted([f for f in os.listdir(cluster_dir) if f.startswith('cluster_') and f.endswith('.txt')])

# Plot each cluster
for i, fname in enumerate(cluster_files):
    cluster_file = os.path.join(cluster_dir, fname)
    plot_points(cluster_file, plt.cm.viridis(i / len(cluster_files)), f'')

# Plot centroids from centroids.txt with red color
centroids_file = os.path.join(cluster_dir, 'centroids.txt')
if os.path.exists(centroids_file):
    plot_centroids(centroids_file, 'red', '')

# Styling
plt.xlabel('X')
plt.ylabel('Y')
plt.legend()
plt.grid(True)
plt.show()
