import java.util.Scanner;

public class exercicioModulo7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int num1;
        int num2;

        System.out.println("Digite o primeiro numero: ");
        num1 = scanner.nextInt();

        System.out.println("Digite o segundo numero: ");
        num2 = scanner.nextInt();

        if (num1 == num2){
            System.out.println("Os números são iguais!");
        }else if (num1 < num2){
            System.out.println("O maior número é:" + num2);
        }else{
            System.out.println("O maior número é:" + num1);
        }

       scanner.close();
    }
}
