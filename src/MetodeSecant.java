/**
 * Program Metode Secant
 *
 * <p>Program ini menggunakan metode numerik <b>Secant</b> untuk mencari akar dari fungsi
 * non-linear. Fungsi yang digunakan dalam contoh ini adalah:
 *
 * <pre>
 *     f(x) = x^2 + x - 2
 * </pre>
 *
 * Program akan melakukan iterasi hingga nilai fungsi mendekati nol (akar ditemukan)
 * atau jumlah iterasi maksimum tercapai.
 *
 * <p><b>Konsep Metode Secant:</b><br>
 * Metode ini menggunakan dua tebakan awal (x0 dan x1), lalu menghitung titik potong
 * garis secant yang mendekati akar fungsi.
 *
 * Rumus:
 * <pre>
 *     x2 = x1 - f(x1) * ((x1 - x0) / (f(x1) - f(x0)))
 * </pre>
 *
 * <p><b>Dibuat oleh:</b> [Nama Kamu]
 * <b>Tanggal:</b> 30 Oktober 2025
 */
public class MetodeSecant {

    /**
     * Fungsi yang ingin dicari akarnya.
     *
     * @param x nilai input
     * @return hasil perhitungan fungsi f(x) = x² + x - 2
     */
    public static double f(double x) {
        return x * x + x - 2;
    }

    /**
     * Method utama untuk menjalankan program Metode Secant.
     *
     * <p>Langkah-langkah utama:
     * <ol>
     *   <li>Menetapkan tebakan awal x0 dan x1.</li>
     *   <li>Melakukan iterasi hingga fungsi mendekati nol atau iterasi maksimum tercapai.</li>
     *   <li>Menampilkan hasil perhitungan tiap iterasi dalam bentuk tabel.</li>
     * </ol>
     *
     * @param args argumen baris perintah (tidak digunakan dalam program ini)
     */
    public static void main(String[] args) {
        double x0 = 0;      // Tebakan awal pertama
        double x1 = 2;      // Tebakan awal kedua
        double toleransi = 0.001; // Batas toleransi kesalahan
        int iterasiMaks = 20;     // Batas maksimum iterasi

        double x2 = 0;
        int iterasi = 0;

        System.out.println("Iterasi\t\tx0\t\tx1\t\tx2\t\tf(x2)");
        System.out.println("bbk");

        do {
            double fx0 = f(x0);
            double fx1 = f(x1);

            // Cegah pembagian dengan nol
            if (fx1 - fx0 == 0) {
                System.out.println("Terjadi pembagian dengan nol! Iterasi dihentikan.");
                break;
            }

            // Rumus metode secant
            x2 = x1 - fx1 * ((x1 - x0) / (fx1 - fx0));

            // Tampilkan hasil iterasi
            System.out.printf("%d\t\t%.6f\t%.6f\t%.6f\t%.6f\n",
                    iterasi + 1, x0, x1, x2, f(x2));

            // Perbarui nilai untuk iterasi berikutnya
            x0 = x1;
            x1 = x2;
            iterasi++;

        } while (Math.abs(f(x2)) > toleransi && iterasi < iterasiMaks);

        System.out.println("\nAkar hampiran = " + x2);
        System.out.println("Diperoleh setelah " + iterasi + " iterasi");
    }
}
