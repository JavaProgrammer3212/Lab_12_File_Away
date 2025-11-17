import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import static java.nio.file.StandardOpenOption.CREATE;
public class FileInspector {
    public static void main(String[] args) {
        //must use try-catch

        JFileChooser chooser = new JFileChooser();
        File workingDirectory = new File(System.getProperty("user.dir")+"\\src");
        chooser.setCurrentDirectory(workingDirectory);

        File chosenFile;

        try {

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                chosenFile = chooser.getSelectedFile();
                Path filePath = chosenFile.toPath();

                InputStream in = new BufferedInputStream(Files.newInputStream(filePath, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                int numOfLines = 0;
                int numOfWords = 0;
                int numOfCharacters = 0;
                while (reader.ready()) {
                    String line = reader.readLine();
                    System.out.println(line);
                    numOfLines += 1;
                    numOfWords += line.split(" ").length;
                    numOfCharacters += line.length();
                }
                System.out.println();
                System.out.println("File Summary:");
                System.out.println("The above content resides within the file named "+chosenFile.getName());
                System.out.println("The number of lines in the file was "+numOfLines);
                System.out.println("The number of words in the file was "+numOfWords);
                System.out.println("The number of characters in the file was "+numOfCharacters); //spaces counted as a character

            }
            else {
                System.out.println("No file selected!!! ... exiting.\nRun the program again and select a file.");
            }

        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}
