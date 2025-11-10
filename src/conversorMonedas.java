import java.util.Scanner;
public class conversorMonedas {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("hola amigo, bienvenido al conversor de monedas!");
        System.out.print("ingresa el valor de monedas en pesos : ");
        double pesos = scanner.nextDouble();

         System.out.println("elije una moneda de cambio: ");
         System.out.println("1 USD");
         System.out.println("2 EUR");
         System.out.println("3 MXN");
         System.out.print("opciones :");
         int opciones = scanner.nextInt();

         System.out.println("escogidte la opcion : "+ opciones);

        double tasaDolar = 0.00026;
        double tasaEuro = 0.00024;
        double tasaMex = 0.0046;

        double resultado = 0;
        boolean valido = true;

        switch (opciones){
             case 1 :
                 resultado = tasaDolar * pesos;
                 System.out.println("cambio : " + resultado + " USD");
                 break;
            case 2 :
                resultado = tasaEuro * pesos;
                System.out.println("cambio : " + resultado + " EUR");
                break;
            case 3 :
                resultado = tasaMex * pesos;
                System.out.println("cambio : " + resultado + " MXN");
                break;
            default:
                System.out.println("ingresa algo correcto no ves que solo hay 3 opciones tonto");
                valido = false;
         }

         if(valido){
             System.out.println("cambio realizado con exito");
         }




    }
}
