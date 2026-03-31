import java.util.Scanner;

public class CompraTotal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();

        System.out.print("Ingrese la cantidad: ");
        int cantidad = scanner.nextInt();

        double resultado = calcularTotal(precio, cantidad);

        System.out.println("El total a pagar es: $" + resultado);
    }

    public static double calcularTotal(double precio, int cantidad) {
        return precio * cantidad;
    }
}