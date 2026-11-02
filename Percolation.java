
public class Percolation {
    private int cells = 0;
    boolean open[][];
    int isOpenNum = 0;
    private UnionFind uf;
    int siden;

    public Percolation(int n) {
        cells = n * n + 2;
        open = new boolean[n][n];
        uf = new WeightedQuickUnion(cells);
        isOpenNum = 0;
        siden = n;

    }

    private int toABS(int row, int col) {
        return row * siden + col;
    }

    public void open(int row, int col) {
        if (isOpen(row, col)) {
            return;
        }
        open[row][col] = true;
        isOpenNum++;

        if (row < siden - 1 && isOpen(row + 1, col)) {
            uf.union(toABS(row, col), toABS(row + 1, col));
        }

        if (row > 0 && isOpen(row - 1, col)) {
            uf.union(toABS(row, col), toABS(row - 1, col));
        }

        if (col < siden - 1 && isOpen(row, col + 1)) {
            uf.union(toABS(row, col), toABS(row, col + 1));
        }

        if (col > 0 && isOpen(row, col - 1)) {
            uf.union(toABS(row, col), toABS(row, col - 1));
        }

        if (row == 0) {
            uf.union(toABS(row, col), siden * siden);
        }

        if (row == siden - 1) {
            uf.union(toABS(row, col), siden * siden + 1);
        }

    }

    public boolean isOpen(int row, int col) {
        return open[row][col];

    }

    public boolean isFull(int row, int col) {
        return uf.connected(row * siden + col, siden * siden);

    }

    public int numberOfOpenSites() {
        return isOpenNum;

    }

    public boolean percolates() {
        return uf.connected(siden * siden, siden * siden + 1);
    }

    public static void main(String[] args) {

    }
}
