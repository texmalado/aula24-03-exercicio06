import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        // Nome: Rafael Caetano Braga
        // Matrícula: 1261937255

        Scanner scanner = new Scanner(System.in);

        int num;
        int mult = 1;

        System.out.println("Digite o número: ");
        num = scanner.nextInt();

        while (mult <= 10) {
            int cal = num * mult;
            System.out.printf("%d X %d = %d%n", num, mult, cal);
            mult++;          
        }
    }
}