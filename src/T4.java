import java.util.Arrays;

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

        Data.multiplyScalarVectorPart(monitor.d, monitor.B, Data.H*3, Data.H*4, monitor.dB);
        Data.multiplyVectorMatrixPart(monitor.Z, monitor.MM, Data.H*3, Data.H*4, monitor.ZMM);
        Data.multiplyMatrixPart(monitor.MX, monitor.MT, Data.H*3, Data.H*4, monitor.MXMT);
        Data.multiplyVectorPart(monitor.B, monitor.Z, Data.H*3, Data.H*4, monitor.BZ);

        monitor.signalStage();
        monitor.waitStage();

        Data.addVectorPart(monitor.dB, monitor.ZMM, Data.H*3, Data.H*4, monitor.dBZMM);
        Data.multiplyVectorPart(monitor.BZ, monitor.Z, Data.H*3, Data.H*4, monitor.A);

        monitor.signalStage();
        monitor.waitStage();

        Data.multiplyVectorMatrixPart(monitor.dBZMM, monitor.MXMT, Data.H*3, Data.H*4, monitor.dBZMMMXMT);

        monitor.signalStage();
        monitor.waitStage();

        monitor.signalStage();
        monitor.waitStage();

        Data.multiplyScalarVectorPart(monitor.p, monitor.dBZMMMXMT, Data.H*3, Data.H*4, monitor.pdBZMMMXMT);
        Data.addVectorPart(monitor.A, monitor.pdBZMMMXMT, Data.H*3, Data.H*4, monitor.A);

        monitor.signalStage();
        monitor.waitFinal();

        System.out.println(Arrays.toString(monitor.A));

        System.out.println("T4 Result");
    }
}
