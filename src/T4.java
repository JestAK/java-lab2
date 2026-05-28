public class T4 extends Thread {
    private final Data monitor;
    public T4(Data monitor) {this.monitor = monitor;}

    @Override
    public void run() {

        System.out.println("T4 is running");

        monitor.Z = monitor.getVector("Enter Z:");
        monitor.MT = monitor.getMatrix("Enter MT:");
        monitor.d = monitor.getScalar("Enter d:");

        monitor.signalInput();
        monitor.waitInput();

        Data.multiplyScalarVectorPart(monitor.d, monitor.B, Data.H*3, Data.N, monitor.dB);
        Data.multiplyVectorMatrixPart(monitor.Z, monitor.MM, Data.H*3, Data.N, monitor.ZMM);
        Data.multiplyMatrixPart(monitor.MX, monitor.MT, Data.H*3, Data.N, monitor.MXMT);
        Data.multiplyVectorPart(monitor.B, monitor.Z, Data.H*3, Data.N, monitor.BZ);

        monitor.signalStage();

        Data.addVectorPart(monitor.dB, monitor.ZMM, Data.H*3, Data.N, monitor.dBZMM);
        Data.multiplyVectorPart(monitor.BZ, monitor.Z, Data.H*3, Data.N, monitor.A);

        monitor.signalStage();

        Data.multiplyVectorMatrixPart(monitor.dBZMM, monitor.MXMT, Data.H*3, Data.N, monitor.dBZMMMXMT);

        monitor.signalStage();

        monitor.signalStage();

        Data.multiplyScalarVectorPart(monitor.p, monitor.dBZMMMXMT, Data.H*3, Data.N, monitor.pdBZMMMXMT);
        Data.addVectorPart(monitor.A, monitor.pdBZMMMXMT, Data.H*3, Data.N, monitor.A);

        monitor.waitFinal();

        System.out.println("Value of MM = ");
        for (double[] row : monitor.MM) {
            System.out.println(java.util.Arrays.toString(row));
        }

        System.out.println("Value of p = " + monitor.p);

        System.out.println("Value of Z = ");
        System.out.println(java.util.Arrays.toString(monitor.Z));

        System.out.println("Value of MT = ");
        for (double[] row : monitor.MT) {
            System.out.println(java.util.Arrays.toString(row));
        }

        System.out.println("Value of B = ");
        System.out.println(java.util.Arrays.toString(monitor.B));

        System.out.println("Value of d = " + monitor.d);

        System.out.println("Value of MX = ");
        for (double[] row : monitor.MX) {
            System.out.println(java.util.Arrays.toString(row));
        }

        System.out.println("Value of A = ");
        System.out.println(java.util.Arrays.toString(monitor.A));

        System.out.println("T4 Finish");
    }
}