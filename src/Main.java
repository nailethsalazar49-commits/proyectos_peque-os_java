//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("bienvenido a la calculadora");

        System.out.println("ingresa el primer numero : ");
        double numberOne = scanner.nextDouble();

        System.out.println("ingresa el segundo numero : ");
        double numberTwo = scanner.nextDouble();

        System.out.println("que operacion deseas hacer? (+ , - , * , /) :");
        char operation = scanner.next().charAt(0);

        double resultado = 0;
        boolean valido = true;

        switch (operation){
            case '+':
                resultado = numberOne + numberTwo;

                break;
            case '-':
                resultado = numberOne - numberTwo;

                break;
            case '*':
                resultado = numberOne * numberTwo;

                break;
            case '/':
                if(numberTwo != 0){
                    resultado = numberOne/numberTwo;
                } else {
                    System.out.println("no puedes dividir por cero pensa un poco mas");
                    valido = false;
                }
                break;
            default: System.out.println("operacion no valida");
            valido = false;
        }
        if (valido){
            System.out.println("su operacion es : "+ resultado);
        }
    }
}