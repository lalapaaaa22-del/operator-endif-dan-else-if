import java.util.Scanner;

public class contohendif {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai kamu: ");
        int nilai = input.nextInt();

        if (nilai >= 90 && nilai <= 100) {
            System.out.println("Nilai kamu: A (Sangat Baik)");
        } else if (nilai >= 75 && nilai < 90) {
            System.out.println("Nilai kamu: B (Baik)");
        } else if (nilai >= 60 && nilai < 75) {
            System.out.println("Nilai kamu: C (Cukup)");
        } else if (nilai >= 0 && nilai < 60) {
            System.out.println("Nilai kamu: D (Kurang)");
        } else {
            System.out.println("Nilai tidak valid!");
        }
        // <-- ini akhir dari struktur if else if else
    }
}
