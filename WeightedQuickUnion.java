
public class WeightedQuickUnion implements UnionFind {
    int[] parent;
    int[] size;
    int count;

    public WeightedQuickUnion(int n) {
        this.parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;

        }
        count = n;
        this.size = new int[n];
        for (int i = 0; i < n; i++) {
            size[i] = 1;

        }

    }

    @Override
    public int find(int a) {
        while (a != parent[a]){
            a = parent[a];
        }
        return a;

    }

    @Override
    public void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB){
            return;
        }
        if (size[rootA] > size[rootB]){
            parent[rootA] = rootB;
            size[rootA] = size[rootA] + size[rootB];
        }
        else {
            parent[rootB] = rootA;
            size[rootB] = size[rootA] + size[rootB];
        }
        count--;
        

    }

    @Override
    public int count() {
        return count;

    }


}
