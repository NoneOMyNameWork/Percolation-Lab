public class QuickFind implements UnionFind {
    int[] id;
    int count;

    public QuickFind(int n) {
        this.id = new int[n];
        for (int i = 0; i < n; i++) {
            id[i] = i;

        }
        count = n;

    }

    @Override
    public void union(int a, int b) {
        if (connected(a, b)) {
            return;
        }
        int idA = id[a];
        int idB = id[b];
        for (int i = 0; i < id.length; i++) {
            if(id[i] == idA){
                id[i] = idB;
            }

        }
        count--;


    }

    @Override
    public int find(int a) {
        return id[a];

    }

    @Override
    public int count() {
        return count;

    }


    public static void main(String[] args) {
        
    }

}
