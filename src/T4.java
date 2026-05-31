public class T4 extends Thread {
    private final Data monitor;
    public T4(Data monitor) {this.monitor = monitor;}

    @Override
    public void run() {

        System.out.println("T4 is running");

        //Введення або генерація даних
        monitor.Z = monitor.getVector("Enter Z:");
        monitor.MT = monitor.getMatrix("Enter MT:");
        monitor.d = monitor.getScalar("Enter d:");

        //Подія 1: Очікування введення даних
        monitor.signalInput();
        monitor.waitInput();

        // КД1: захищене копіювання скаляра d у локальну змінну потоку
        double dLocal = monitor.copyD();
        // КД2: захищене копіювання скаляра p у локальну змінну потоку
        double pLocal = monitor.copyP();

        //Рахування локальних Yн, MQн та накопичення скаляра c
        Data.multiplyScalarVectorPart(dLocal, monitor.B, Data.H*3, Data.N, monitor.J);
        Data.multiplyVectorMatrixPart(monitor.Z, monitor.MM, Data.H*3, Data.N, monitor.R);
        Data.multiplyMatrixPart(monitor.MX, monitor.MT, Data.H*3, Data.N, monitor.MQ);
        //КД3: Доступ до спільного скаляра c, накопичення (редукція) частковими сумами
        monitor.accumulateC(Data.multiplyVectorPart(monitor.B, monitor.Z, Data.H*3, Data.N));
        Data.addVectorPart(monitor.J, monitor.R, Data.H*3, Data.N, monitor.Y);
        Data.sortPart(monitor.Y, Data.H*3, Data.N);

        //Подія 2: Очікування завершення обчислення Yн та сортування, MQн та накопичення скаляра c
        monitor.signalStage();

        // КД4: захищене копіювання акумульованого скаляра c у локальну змінну
        double cLocal = monitor.copyC();

        //Додавання до вектора Aн першого векторного доданка та перше злиття сортування
        Data.multiplyScalarVectorPart(cLocal, monitor.Z, Data.H*3, Data.N, monitor.A);

        //Подія 3: Завершення першого рівня злиття
        monitor.signalStage();

        //Подія 4: Завершення фінального злиття (весь вектор Y відсортовано)
        monitor.signalStage();

        //Рахування Aн
        Data.multiplyVectorMatrixPart(monitor.Y, monitor.MQ, Data.H*3, Data.N, monitor.L);
        Data.multiplyScalarVectorPart(pLocal, monitor.L, Data.H*3, Data.N, monitor.F);
        Data.addVectorPart(monitor.A, monitor.F, Data.H*3, Data.N, monitor.A);

        //Подія 5: Завершення обчислення власної частини результату Aн
        monitor.waitFinal();

        //Виведення вхідних даних та результатів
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
