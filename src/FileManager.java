import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileManager {
    private final Path filePath;

    public FileManager(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public void saveLines(List<String> lines) throws IOException {
        Files.write(filePath, lines);
    }

    public List<String> readLines() throws IOException {
        if (!Files.exists(filePath)) {
            return List.of();
        }
        return Files.readAllLines(filePath);
    }
}
