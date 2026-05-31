import java.util.Scanner;
public class Buscador_de_palabra_ingenieria{
    public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
System.out.print("ingresa un texto largo  : ");
String texto = teclado.nextLine();
//palabra a buscar en el texto
String palabra = "ingenieria ";

int contador = 0;
int indice = texto.indexOf(palabra);
while (indice != -1) {
contador++;
indice = texto.indexOf(palabra, indice + palabra.length());   
}
System.out.println("La palabra 'ingenieria' aparece " + contador + " veces en el texto.");
teclado.close();
    }
}
