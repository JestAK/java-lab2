import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;

public class Data {
    public static final int N = 1000;
    public static final int H = N / 4;

    private static final Scanner scanner = new Scanner(System.in);

    private final Semaphore scannerLock = new Semaphore(1);
    private final CountDownLatch inputReady = new CountDownLatch(3);
    private final CyclicBarrier stageBarrier = new CyclicBarrier(4);
    private final CountDownLatch finishLatch = new CountDownLatch(3);

    public double[][] MM;
    public double[] B;
    public double[][] MX;
    public double p;
    public double[] Z;
    public double[][] MT;
    public double d;

    public double[][] MXMT = new double[N][N];
    public double[] dB = new double[N];
    public double[] ZMM = new double[N];
    public double[] BZ = new double[N];

    public double[] dBZMM = new double[N];

    public double[] dBZMMMXMT = new double[N];

    public double[] pdBZMMMXMT  = new double[N];

    public double[] A = new double[N];



    public static double[] fillVectorRandom(int n) {
        double[] v = new double[n];
        for (int i = 0; i < n; i++) v[i] = (int) (Math.random() * 10);
        return v;
    }

    public static double[][] fillMatrixRandom(int n) {
        double[][] m = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) m[i][j] = (int) (Math.random() * 10);
        return m;
    }

    public double[] readVector(String prompt) {
        scannerLock.acquireUninterruptibly();
        try {
            System.out.println(prompt);
            return parseStringForArray(scanner.nextLine());
        } finally {
            scannerLock.release();
        }
    }

    public double[][] readMatrix(String prompt) {
        scannerLock.acquireUninterruptibly();
        try {
            System.out.println(prompt);
            String input;
            double[][] matrix = new double[N][N];

            for (int i = 0; i < N; i++) {
                input = scanner.nextLine();
                matrix[i] = parseStringForArray(input);
            }

            return matrix;
        } finally {
            scannerLock.release();
        }
    }

    public double readScalar(String prompt) {
        scannerLock.acquireUninterruptibly();
        try {
            System.out.println(prompt);
            return Double.parseDouble(scanner.nextLine());
        } finally {
            scannerLock.release();
        }
    }

    public double[] getVector(String prompt) {
        if (N <= 4) {
            return readVector(prompt);
        } else {
            return fillVectorRandom(N);
        }
    }

    public double[][] getMatrix(String prompt) {
        if (N <= 4) {
            return readMatrix(prompt);
        } else {
            return fillMatrixRandom(N);
        }
    }

    public double getScalar(String prompt) {
        if (N <= 4) return readScalar(prompt);
        else return (int) (Math.random() * 5);
    }

    public static double[] parseStringForArray(String line) {
        return Arrays.stream(line.split(" ")).mapToDouble(Double::parseDouble).toArray();
    }

    public static void addVectorPart(double[] a, double[] b, int start_i, int end_i, double[] target){
        for (int i = start_i; i < end_i; i++) {
            target[i] = a[i] + b[i];
        }
    }

    public static void multiplyMatrixPart(double[][] a, double[][] b, int start_i, int end_i, double[][] target) {
        for (int i = start_i; i < end_i; i++) {
            for (int j = 0; j < b[0].length; j++) {
                double addResult = 0;

                for (int k = 0; k < a[0].length; k++) {
                    addResult += a[i][k] * b[k][j];
                }

                target[i][j] = addResult;
            }
        }
    }

    public static void multiplyVectorMatrixPart(double[] a, double[][] b, int start_i, int end_i, double[] target) {
        for (int i = start_i; i < end_i; i++) {
            for (int j = 0; j < b[0].length; j++) {
                double addResult = 0;

                for (int k = 0; k < a.length; k++) {
                    addResult += a[k] * b[k][j];
                }

                target[i] = addResult;
            }
        }
    }

    public static void multiplyScalarVectorPart(double a, double[] b, int start_i, int end_i, double[] target) {
        for (int i = start_i; i < end_i; i++) {
            target[i] = b[i] * a;
        }
    }

    public static void multiplyVectorPart(double[] a, double[] b, int start_i, int end_i, double[] target) {
        for (int i = start_i; i < end_i; i++) {
            target[i] = a[i] * b[i];
        }
    }

    public static void sortVector(double[] vector) {
        Arrays.sort(vector);
    }

    public void signalInput() {
        inputReady.countDown();
    }

    public void waitInput() {
        try {
            inputReady.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void signalStage() {
        try {
            stageBarrier.await();
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }

    public void signalFinal() {
        finishLatch.countDown();
    }

    public void waitFinal() {
        try {
            finishLatch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}