import java.util.Arrays;
import java.util.Scanner;

public class Data {
    public static final int N = 1000;
    public static final int H = N / 4;

    private static final Scanner scanner = new Scanner(System.in);

    private int inputCounter = 0;
    private int barrierCounter = 0;
    private int exitedThreads = 0;
    private int generation = 0;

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

    public synchronized double[] readVector(String prompt) {
        System.out.println(prompt);
        return parseStringForArray(scanner.nextLine());
    }

    public synchronized double[][] readMatrix(String prompt) {
        System.out.println(prompt);
        String input;
        double[][] matrix = new double[N][N];

        for (int i = 0; i < N; i++) {
            input = scanner.nextLine();
            matrix[i] = parseStringForArray(input);
        }

        return matrix;
    }

    public synchronized double readScalar(String prompt) {
        System.out.println(prompt);
        return Double.parseDouble(scanner.nextLine());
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
        else return (int) (Math.random() * 5) + 1;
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

    public synchronized void signalInput() {
        inputCounter++;
        if (inputCounter == 3) {
            notifyAll();
        }
    }

    public synchronized void waitInput() {
        while (inputCounter < 3) {
            try { wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }

    public synchronized void signalStage() {
        barrierCounter++;
        if (barrierCounter == 4) {
            exitedThreads = 0;
            notifyAll();
        }
    }

    public synchronized void waitFinal() {
        while (barrierCounter < 4) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public synchronized void waitStage() {
        int currentGeneration = generation;

        while (barrierCounter < 4) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        exitedThreads++;

        if (exitedThreads == 4) {
            barrierCounter = 0;
            generation++;
            notifyAll();
        } else {
            while (currentGeneration == generation) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
