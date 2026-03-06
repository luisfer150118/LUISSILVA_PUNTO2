import java.util.Scanner;

public class Metodo {
    Scanner sc = new Scanner(System.in);
    public Producto[][] iniciarMatriz(int n){
        return new Producto[n][n];

    }
    public void llenarMatriz(Producto[][] m){
       
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("Ingrese su producto ");
                
                System.out.println("Ingresar su producto");
                String Nom_producto=sc.next();
                System.out.println("Ingresa la cantidad de productos");
                int cantidad =sc.nextInt();
                Producto o = new Producto();
                o.setNom_producto(Nom_producto);
                o.setCantidad(cantidad);
                m[i][j]=o;


                
            }
            
        }

    }
    public int sumarCantidad(Producto[][] M){
        int total=0;
        for (int i = 0; i < M.length; i++) {
            for (int j = 0; j < M.length; j++) {
                total=total+M[i][j].getCantidad();
                
            }
            
        }



        return total;
    }
    
}
