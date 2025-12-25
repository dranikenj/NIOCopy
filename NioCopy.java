
import java.nio.file.*;

public class NioCopy {

    public static void main(String[] args) throws Exception {

        Path src1 = Paths.get("file1.txt");
        Path src2 = Paths.get("file2.txt");

        long start = System.currentTimeMillis();

        // Синхронно
        Files.copy(src1, Paths.get("nio_copy1.txt"), StandardCopyOption.REPLACE_EXISTING);
        Files.copy(src2, Paths.get("nio_copy2.txt"), StandardCopyOption.REPLACE_EXISTING);

        long end = System.currentTimeMillis();
        System.out.println("NIO синхронно: " + (end - start) + " мс");

        // Асинхронно
        start = System.currentTimeMillis();

        Thread t1 = new Thread(() -> {
            try {
                Files.copy(src1, Paths.get("nio_copy3.txt"), StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception ignored) {}
        });

        Thread t2 = new Thread(() -> {
            try {
                Files.copy(src2, Paths.get("nio_copy4.txt"), StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception ignored) {}
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        end = System.currentTimeMillis();
        System.out.println("NIO асинхронно: " + (end - start) + " мс");
    }
}
