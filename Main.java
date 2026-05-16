import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        double gajiGolongan;
        double gajiLembur = 0.0;
        double totalGaji;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Masukkan golongan karyawan (A/B/C): ");
        String golongan = scanner.nextLine();
        switch (golongan.toUpperCase()) {
            case "A" -> gajiGolongan = 5_000_000.0;
            case "B" -> gajiGolongan = 6_500_000.0;
            case "C" -> gajiGolongan = 9_500_000.0;
            default -> throw new AssertionError("Golongan tidak valid: " + golongan);
        }
        System.out.println("Masukkan jumlah jam lembur: ");
        int jamLembur = scanner.nextInt();
        if (jamLembur < 0) {
            throw new IllegalArgumentException("Jumlah jam lembur tidak boleh negatif: " + jamLembur);
        }
        if (jamLembur == 1) {
            gajiLembur = gajiGolongan * 0.3;
        } else if (jamLembur == 2) {
            gajiLembur = gajiGolongan * 0.32;
        } else if (jamLembur == 3) {
            gajiLembur = gajiGolongan * 0.34;
        } else if (jamLembur == 4) {
            gajiLembur = gajiGolongan * 0.36;
        } else if (jamLembur >= 5) {
            gajiLembur = gajiGolongan * 0.38;
        }
        totalGaji = gajiGolongan + gajiLembur;
        System.out.println("Total gaji karyawan: " + totalGaji);
    }
}