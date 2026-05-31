// Програмне забезпечення високопродуктивних комп'ютерних систем
// Лабораторна робота ЛР2.2. Мова Java. Семафори, критичні секції, атомік-змінні, бар’єрі
// A = p * (sort(d * B + Z * MM) * (MX * MT)) + (B * Z) * Z
// Каліберда Антон Дмитрович ІМ-32
// 31.05.2026


public class Main {
    public static void main(String[] args) {
        Data monitor = new Data();

        T1 t1 = new T1(monitor);
        T2 t2 = new T2(monitor);
        T3 t3 = new T3(monitor);
        T4 t4 = new T4(monitor);

        t1.setPriority(10);
        t2.setPriority(8);
        t3.setPriority(6);
        t4.setPriority(4);

        long startTime = System.currentTimeMillis();

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Duration: " + (endTime - startTime) + " ms");
    }
}