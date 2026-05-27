public class T2 extends Thread {
    private final Data monitor;
    public T2(Data monitor) {this.monitor = monitor;}

    @Override
    public void run() {

        System.out.println("T2 is running");

        monitor.waitInput();

        Data.multiplyScalarVectorPart(monitor.d, monitor.B, Data.H*1, Data.H*2, monitor.dB);
        Data.multiplyVectorMatrixPart(monitor.Z, monitor.MM, Data.H*1, Data.H*2, monitor.ZMM);
        Data.multiplyMatrixPart(monitor.MX, monitor.MT, Data.H*1, Data.H*2, monitor.MXMT);
        Data.multiplyVectorPart(monitor.B, monitor.Z, Data.H*1, Data.H*2, monitor.BZ);

        monitor.signalStage();
        monitor.waitStage();

        Data.addVectorPart(monitor.dB, monitor.ZMM, Data.H*1, Data.H*2, monitor.dBZMM);
        Data.multiplyVectorPart(monitor.BZ, monitor.Z, Data.H*1, Data.H*2, monitor.A);

        monitor.signalStage();
        monitor.waitStage();

        Data.multiplyVectorMatrixPart(monitor.dBZMM, monitor.MXMT, Data.H*1, Data.H*2, monitor.dBZMMMXMT);

        monitor.signalStage();
        monitor.waitStage();

        monitor.signalStage();
        monitor.waitStage();

        Data.multiplyScalarVectorPart(monitor.p, monitor.dBZMMMXMT, Data.H*1, Data.H*2, monitor.pdBZMMMXMT);
        Data.addVectorPart(monitor.A, monitor.pdBZMMMXMT, Data.H*1, Data.H*2, monitor.A);

        monitor.signalStage();

        System.out.println("T2 Result");
    }
}
