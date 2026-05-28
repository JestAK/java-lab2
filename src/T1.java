public class T1 extends Thread {
    private final Data monitor;
    public T1(Data monitor) {this.monitor = monitor;}

    @Override
    public void run() {

        System.out.println("T1 is running");

        monitor.MM = monitor.getMatrix("Enter MM:");
        monitor.B = monitor.getVector("Enter B:");
        monitor.MX = monitor.getMatrix("Enter MX:");

        monitor.signalInput();
        monitor.waitInput();

        Data.multiplyScalarVectorPart(monitor.d, monitor.B, Data.H*0, Data.H*1, monitor.dB);
        Data.multiplyVectorMatrixPart(monitor.Z, monitor.MM, Data.H*0, Data.H*1, monitor.ZMM);
        Data.multiplyMatrixPart(monitor.MX, monitor.MT, Data.H*0, Data.H*1, monitor.MXMT);
        Data.multiplyVectorPart(monitor.B, monitor.Z, Data.H*0, Data.H*1, monitor.BZ);

        monitor.signalStage();

        Data.addVectorPart(monitor.dB, monitor.ZMM, Data.H*0, Data.H*1, monitor.dBZMM);
        Data.multiplyVectorPart(monitor.BZ, monitor.Z, Data.H*0, Data.H*1, monitor.A);

        monitor.signalStage();

        Data.multiplyVectorMatrixPart(monitor.dBZMM, monitor.MXMT, Data.H*0, Data.H*1, monitor.dBZMMMXMT);

        monitor.signalStage();

        Data.sortVector(monitor.dBZMMMXMT);

        monitor.signalStage();

        Data.multiplyScalarVectorPart(monitor.p, monitor.dBZMMMXMT, Data.H*0, Data.H*1, monitor.pdBZMMMXMT);
        Data.addVectorPart(monitor.A, monitor.pdBZMMMXMT, Data.H*0, Data.H*1, monitor.A);

        monitor.signalFinal();

        System.out.println("T1 Finish");
    }
}