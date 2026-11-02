
public class QuickUnion implements UnionFind {
    int count;
    int[] parent;

    public QuickUnion(int n) {
        this.parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;

        }
        count = n;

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
        parent[rootA] = rootB;
        count--;

    }

    @Override
    public int count() {
        return count;

    }

    public static void main(String[] args) {

    }
}
