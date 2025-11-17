import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;
public class DataSaver {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        ArrayList<String> recs = new ArrayList<>();

        boolean loop = true;

        do {

            String dataInput = SafeInput.getNonZeroLenString(scan, "Please enter your data entry for the .csv file [First, Last, ID #, Email, YoB]");
            recs.add(dataInput);

            loop = SafeInput.getYNConfirm(scan, "Would you like to add another record [Y/N]");

        } while(loop == true);

        String fileName = SafeInput.getNonZeroLenString(scan, "Please enter the name of the file you would like to write these data entries");

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path filePath = Paths.get(workingDirectory.getPath() + "\\src\\"+fileName+".csv");

        try {

            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(filePath, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for (String rec : recs) {
                writer.write(rec, 0, rec.length());
                writer.newLine();

            }
            writer.close();
            System.out.println("Data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
