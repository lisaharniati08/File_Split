import java.io.*;
import java.util.*;

public class FileSplit {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // 1. INPUT FILE
            System.out.print("Masukkan path file teks: ");
            String filePath = scanner.nextLine();

            // Baca seluruh isi file
            List<String> lines = readFile(filePath);

            // Masukkan ke Queue
            Queue<String> queue = new LinkedList<>(lines);

            // 2. INPUT JUMLAH BAGIAN PEMOTONGAN
            System.out.print("Ingin dibagi menjadi berapa bagian? ");
            int parts = scanner.nextInt();

            if (parts <= 0) {
                System.out.println("Jumlah bagian harus > 0");
                return;
            }

            // Hitung ukuran tiap bagian
            int totalLines = queue.size();
            int linesPerPart = (int) Math.ceil(totalLines / (double) parts);

            // 3. PROSES PEMOTONGAN MENGGUNAKAN QUEUE
            for (int i = 1; i <= parts; i++) {
                List<String> chunk = new ArrayList<>();

                for (int j = 0; j < linesPerPart && !queue.isEmpty(); j++) {
                    chunk.add(queue.remove());
                }

                // Simpan hasil potongan ke file baru
                String outputFileName = "output_part_" + i + ".txt";
                saveFile(outputFileName, chunk);

                System.out.println("Bagian ke-" + i + " disimpan ke: " + outputFileName);
            }

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }

    // Fungsi baca file
    public static List<String> readFile(String path) throws IOException {
        List<String> lines = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        while ((line = br.readLine()) != null) {
            lines.add(line);
        }
        br.close();
        return lines;
    }

    // Fungsi simpan file
    public static void saveFile(String path, List<String> content) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(path));
        for (String line : content) {
            bw.write(line);
            bw.newLine();
        }
        bw.close();
    }
}
