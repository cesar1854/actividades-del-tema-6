import java.util.Scanner;
public class Convertidor_de_nombres {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String nombreCompleto;
        
        while (true){
            System.out.print("Ingrese su nombre completo: ");
            nombreCompleto = sc.nextLine();
            //convertir a mayusculas el nombre 
            String nombreMayusculas = nombreCompleto.toUpperCase();
            System.out.println("Nombre en mayúsculas: " + nombreMayusculas);

            //condicion de salida del porgrama
            if (nombreCompleto.equalsIgnoreCase("salir")){
                System.out.println("Programa terminado.");
                break;
            }
sc.close();
        }
    }
}
