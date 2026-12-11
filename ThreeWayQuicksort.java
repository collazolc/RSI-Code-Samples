public class ThreeWayQuicksort {

    // Sorts the whole array. strategy: "first", "median", "random", "median random"
    // Subarrays with fewer than M elements are finished with insertion sort.
    public void sort(Comparable[] a, String strategy, int M) {
        sort(a, 0, a.length - 1, strategy, M);
    }

    private void sort(Comparable[] a, int lo, int hi, String strategy, int M) {
        if (hi <= lo) return;
        if (hi - lo + 1 < M) {
            insertionSort(a, lo, hi);
            return;
        }

        Comparable v = getPivot(a, lo, hi, strategy);

        // Dijkstra 3-way partition: a[lo..lt-1] < v, a[lt..gt] == v, a[gt+1..hi] > v
        int lt = lo, gt = hi, i = lo;
        while (i <= gt) {
            int cmp = a[i].compareTo(v);
            if (cmp < 0)      exch(a, lt++, i++);
            else if (cmp > 0) exch(a, i, gt--);
            else              i++;
        }

        sort(a, lo, lt - 1, strategy, M);
        sort(a, gt + 1, hi, strategy, M);
    }

    // Returns the pivot VALUE for a[lo..hi]
    public Comparable getPivot(Comparable[] a, int lo, int hi, String strategy) {
        int mid = lo + (hi - lo) / 2;
        switch (strategy) {
            case "first":
                return a[lo];
            case "median":
                return median(a[lo], a[mid], a[hi]);
            case "random":
                return a[randomIndex(lo, hi)];
            case "median random":
                return median(a[randomIndex(lo, hi)], a[randomIndex(lo, hi)], a[randomIndex(lo, hi)]);
            default:
                throw new IllegalArgumentException("Unknown pivot strategy: " + strategy);
        }
    }

    // Sorts a[lo..hi] inclusive
    public void insertionSort(Comparable[] a, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            Comparable x = a[i];
            int j = i - 1;
            while (j >= lo && a[j].compareTo(x) > 0) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = x;
        }
    }

    private Comparable median(Comparable x, Comparable y, Comparable z) {
        if (x.compareTo(y) < 0) {
            if (y.compareTo(z) < 0) return y;
            return (x.compareTo(z) < 0) ? z : x;
        } else {
            if (x.compareTo(z) < 0) return x;
            return (y.compareTo(z) < 0) ? z : y;
        }
    }

    private int randomIndex(int lo, int hi) {
        return lo + (int) (Math.random() * (hi - lo + 1));
    }

    private void exch(Comparable[] a, int i, int j) {
        Comparable t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
