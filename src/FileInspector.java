import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileInspector {

    public static void main(String[] args) {
        Path selectedPath;

        if (args.length > 0) {
            // Command line argument given: it's the name of a text file in the current directory
            selectedPath = Path.of(args[0]);
        } else {
            // No argument: let the user pick the file, same as Lab 11
            JFileChooser chooser = new JFileChooser();
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
                System.out.println("No file selected. Exiting.");
                System.exit(0);
            }
            selectedPath = chooser.getSelectedFile().toPath();
        }

        // Lazy read (BufferedReader). If your Lab 11 used Files.readAllLines, keep that instead.
        int lineCount = 0;
        try (BufferedReader reader = Files.newBufferedReader(selectedPath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lineCount++;
            }

            System.out.println("\n--- File Report ---");
            System.out.println("File name:   " + selectedPath.getFileName().toString());
            System.out.println("Total lines: " + lineCount);
        } catch (IOException e) {
            System.out.println("An error occurred reading " + selectedPath);
            e.printStackTrace();
        }
    }
}