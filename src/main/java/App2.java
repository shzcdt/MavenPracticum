import java.util.Arrays;
import java.util.Scanner;

public class App2 {
    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        System.out.println("Введите строку -->");
        final String input = scanner.nextLine();
        final String encoded = Arrays.toString(org.apache.commons.codec.binary.Base64.encodeBase64(
                input.getBytes()
        ));
        System.out.println(encoded);
    }
}
