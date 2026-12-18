package lab_8;

import java.io.*;

public class lab_8 {
    public static void main(String[] args) {
        // Encryption key: replace with your last name, first name, and patronymic
        String myKey = "LastName FirstName Patronymic";

        // Text fragment from Variant 5 (translated to English)
        String text = "The source module written in Java cannot avoid these procedures either, "
                + "but here the main feature of Java technology reveals itself - the program is compiled "
                + "into machine instructions not of a specific processor, but into instructions of the so-called "
                + "Java Virtual Machine (JVM), which is a set of instructions together with a system for executing them.";

        String sourceFile = "input.txt";
        String encodedFile = "encoded.txt";
        String decodedFile = "decoded.txt";

        try {
            // 1. Write the initial text to input.txt
            Writer fw = new FileWriter(sourceFile);
            fw.write(text);
            fw.flush();
            fw.close();
            System.out.println("Initial text written to file: " + sourceFile);

            // 2. Encode (input.txt -> encoded.txt)
            processFile(sourceFile, encodedFile, myKey);
            System.out.println("Text encoded to file: " + encodedFile);

            // 3. Decode (encoded.txt -> decoded.txt)
            processFile(encodedFile, decodedFile, myKey);
            System.out.println("Text decoded to file: " + decodedFile);

            System.out.println("\nEncoded text:");
            Reader frEnc = new FileReader(encodedFile);
            int chEnc;
            while ((chEnc = frEnc.read()) != -1) {
                System.out.print((char) chEnc);
            }
            System.out.println();
            frEnc.close();

            // 4. Print the decoded result to the console for verification
            System.out.println("\nDecoded text:");
            Reader fr = new FileReader(decodedFile);
            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
            System.out.println();
            fr.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    // Method for encoding and decoding (XOR operation is reversible)
    public static void processFile(String inputPath, String outputPath, String key) throws IOException {
        Reader input = new FileReader(inputPath);
        Writer output = new FileWriter(outputPath);

        int index = 0;
        int ch;
        while ((ch = input.read()) != -1) {
            int keyChar = key.charAt(index);
            index++;
            if (index == key.length()) {
                index = 0;
            }
            output.write(ch ^ keyChar);
        }

        input.close();
        output.flush();
        output.close();
    }
}