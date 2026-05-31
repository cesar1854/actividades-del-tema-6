import java.time.LocalDate;
import java.util.Scanner;

public class Local_date {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la fecha (yyyy-MM-dd): ");
        String fechaInput = scanner.nextLine();

        LocalDate fecha = LocalDate.parse(fechaInput);

        LocalDate semanaDespues = fecha.plusWeeks(1);
        LocalDate mesAntes = fecha.minusMonths(1);

        System.out.println("Fecha original: " + fecha);
        System.out.println("Fecha una semana después: " + semanaDespues);
        System.out.println("Fecha un mes antes: " + mesAntes);

        scanner.close();
    }
}