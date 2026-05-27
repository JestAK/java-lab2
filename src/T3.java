public class T3 extends Thread {
    private final Data monitor;
    public T3(Data monitor) {this.monitor = monitor;}

    @Override
    public void run() {

        System.out.println("T3 is running");

        monitor.p = monitor.getScalar("Enter p:");

        monitor.signalInput();
        monitor.waitInput();

        Data.multiplyScalarVectorPart(monitor.d, monitor.B, Data.H*2, Data.H*3, monitor.dB);
        Data.multiplyVectorMatrixPart(monitor.Z, monitor.MM, Data.H*2, Data.H*3, monitor.ZMM);
        Data.multiplyMatrixPart(monitor.MX, monitor.MT, Data.H*2, Data.H*3, monitor.MXMT);
        Data.multiplyVectorPart(monitor.B, monitor.Z, Data.H*2, Data.H*3, monitor.BZ);

        monitor.signalStage();
        monitor.waitStage();

        Data.addVectorPart(monitor.dB, monitor.ZMM, Data.H*2, Data.H*3, monitor.dBZMM);
        Data.multiplyVectorPart(monitor.BZ, monitor.Z, Data.H*2, Data.H*3, monitor.A);

        monitor.signalStage();
        monitor.waitStage();

        Data.multiplyVectorMatrixPart(monitor.dBZMM, monitor.MXMT, Data.H*2, Data.H*3, monitor.dBZMMMXMT);

        monitor.signalStage();
        monitor.waitStage();

        monitor.signalStage();
        monitor.waitStage();

        Data.multiplyScalarVectorPart(monitor.p, monitor.dBZMMMXMT, Data.H*2, Data.H*3, monitor.pdBZMMMXMT);
        Data.addVectorPart(monitor.A, monitor.pdBZMMMXMT, Data.H*2, Data.H*3, monitor.A);

        monitor.signalStage();

        System.out.println("T3 Result");
    }
}
