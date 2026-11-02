import java.util.Random;

/**
 * This class performs a monte carlo simulation of the Latice Percolation
 * problem. A lattice is an n x n square of cells. During the simulation,
 * individual cells are set to open until the complete lattic percolates
 * from top to bottom. The fraction of open sites needed to percolate is
 * collected during each trial and analyzed in the accompanying methods
 * below.
 */
public class PercolationStats {
    private double[] openPcn;
    private double t = 0;
    public int r = 0;
    public int c = 0;


    public PercolationStats(int n, int trials) {
        this.openPcn = new double[trials];
        for (int i = 0; i < trials; i++) {
            Percolation p = new Percolation(n);
            while (!p.percolates()) {
                r = (int) (Math.random() * n);
                c = (int) (Math.random() * n);
                p.open(r, c);
                openPcn[i] = (double) p.numberOfOpenSites() / (double) (n * n);
            }

        }
        t = trials;

    }


    public double mean() {
        return Stats.mean(openPcn);

    }


    public double stdDev() {
        return Stats.std(openPcn);

    }


    public double confidenceLo() {
        return mean() - (1.96 * stdDev()) / (Math.sqrt(t));

    }


    public double confidenceHi() {
        return mean() + (1.96 * stdDev()) / (Math.sqrt(t));

    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage is: java PercolationStats [size] [number of trials]");
            System.exit(1);
        }

        int n = Integer.parseInt(args[0]);
        int t = Integer.parseInt(args[1]);

        PercolationStats ps = new PercolationStats(n, t);

        System.out.println("mean                    = " + ps.mean());
        System.out.println("stddev:                 = " + ps.stdDev());
        System.out.println("95% confidence interval = [" + ps.confidenceLo() + ", " + ps.confidenceHi() + "]");
    }
}
