import java.util.Scanner;

// Implementasi Runnable untuk mengeksekusi perhitungan di dalam thread
class SumTask implements Runnable {
    private int start;
    private int end;
    private long partialSum;
    private String threadName;

    public SumTask(int start, int end, String threadName) {
        this.start = start;
        this.end = end;
        this.partialSum = 0;
        this.threadName = threadName;
    }

    @Override
    public void run() {
        System.out.println(threadName + " mengerjakan tugas: Menjumlahkan " + start + " - " + end);
        for (int i = start; i <= end; i++) {
            partialSum += i;
        }
        System.out.println("-> Hasil parsial " + threadName + ": " + partialSum);
    }

    // Metode untuk mengambil hasil akhir setiap parsial yang sudah dijumlah
    public long getPartialSum() {
        return partialSum;
    }
}

public class PenjumlahanParalel {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan Jumlah Thread: ");
        int jumlahThread = scanner.nextInt();
        System.out.print("Masukkan Angka Akhir: ");
        int angkaAkhir = scanner.nextInt();

        Thread[] threads = new Thread[jumlahThread];
        SumTask[] tasks = new SumTask[jumlahThread];

        // Mekanisme Divide and Conquer
        int range = angkaAkhir / jumlahThread;
        int sisa = angkaAkhir % jumlahThread;
        int currentStart = 1;

        System.out.println("\n--- PROSES PARALEL DIMULAI ---");
        for (int i = 0; i < jumlahThread; i++) {
            int currentEnd = currentStart + range - 1;
            
            // Jika ini merupakan thread terakhir, berikan sisa angkanya ke thread ini
            if (i == jumlahThread - 1) {
                currentEnd += sisa;
            }

            tasks[i] = new SumTask(currentStart, currentEnd, "Thread " + (i + 1));
            threads[i] = new Thread(tasks[i]);
            threads[i].start();

            // Set current start untuk thread berikutnya
            currentStart = currentEnd + 1;
        }

        long totalSum = 0;
        
        // Synchronization: Menunggu seluruh thread selesai bekerja
        for (int i = 0; i < jumlahThread; i++) {
            threads[i].join(); 
            // Setelah dipastikan tergabung (selesai), hasil parsial diambil dan ditambahkan secara aman
            totalSum += tasks[i].getPartialSum();
        }

        System.out.println("\n--- HASIL AKHIR ---");
        System.out.println("Total Penjumlahan (1 hingga " + angkaAkhir + ") adalah: " + totalSum);
        
        scanner.close();
    }
}