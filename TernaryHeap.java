public class TernaryHeap<T extends Comparable<T>> {
    private T[] pq;    // pq[1..N], root at index 1
    private int N;

    // Heap holds capacity slots (filled later with modify)
    @SuppressWarnings("unchecked")
    public TernaryHeap(int capacity) {
        pq = (T[]) new Comparable[capacity + 1];
        N = capacity;
    }

    public int getN() { return N; }

    public void modify(int i, T value) { pq[i] = value; }

    public void exchange(int i, int j) {
        T t = pq[i];
        pq[i] = pq[j];
        pq[j] = t;
    }

    // Children of k: 3k-1, 3k, 3k+1.  Parent of k: (k+1)/3.
    private void sink(int k, int n) {
        while (3 * k - 1 <= n) {
            int first = 3 * k - 1;
            int max = first;
            for (int c = first + 1; c <= first + 2 && c <= n; c++) {
                if (pq[max].compareTo(pq[c]) < 0) max = c;
            }
            if (pq[k].compareTo(pq[max]) >= 0) break;
            exchange(k, max);
            k = max;
        }
    }

    // Sorts pq[1..N] in ascending order, in place
    public void heapsort() {
        int n = N;
        for (int k = (n + 1) / 3; k >= 1; k--) sink(k, n);   // build heap
        while (n > 1) {
            exchange(1, n--);
            sink(1, n);
        }
    }

    public void printHeap() {
        for (int i = 1; i <= N; i++) System.out.print(pq[i] + " ");
        System.out.println();
    }
}
