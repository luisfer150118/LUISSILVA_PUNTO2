import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        
    System.out.println("Ingrese el tamaño de la matriz");
        int n =sc.nextInt();
        Producto[][] matriz = Producto.iniciarMatriz(n);
        Producto.llenarMatriz(matriz);
        int total =Producto.sumarCantidad(matriz);
        System.out.println("El total de inventario es: " + total);


    }
}
