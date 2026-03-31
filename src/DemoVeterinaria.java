import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Scanner;

public class DemoVeterinaria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<PacienteMascota> especie = new ArrayList<>();

        LocalDate[] fechas = {
                LocalDate.of(2026, Month.APRIL, 15),
                LocalDate.of(2026, Month.MAY, 10),
                LocalDate.of(2026, Month.JUNE, 5)
        };

        Especie[] especies = {
                Especie.CANINO,
                Especie.FELINO,
                Especie.EXOTICO
        };

        for (int i = 0; i < 3; i++) {

            System.out.println("\nINGRESO DE DATO");

            System.out.print("ingrese el nombre : ");
            String nombremascota = scanner.nextLine();

            System.out.print("ingrese el peso : ");
            float pesoideal = scanner.nextFloat();
            scanner.nextLine();

            System.out.print("ingrese el nombre del dueño: ");
            String nombredueño = scanner.nextLine();

            PacienteMascota xx = new PacienteMascota(
                    nombremascota,
                    especies[i],
                    pesoideal,
                    nombredueño,
                    fechas[i]
            );

            especie.add(xx);
        }

        int opcion;
        do {
            System.out.println("\n-MENU");
            System.out.println("1. lista pacientes");
            System.out.println("2. dias para vacuna");
            System.out.println("3. actualizar nombre de red al nombre veterinaria");
            System.out.println("4. salir");
            System.out.print("elija: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\nlista de los pacientes");
                    for (PacienteMascota xx : especie) {
                        System.out.println(xx);
                    }
                    break;

                case 2:
                    System.out.println("\ndias para la vacuna");
                    for (PacienteMascota p : especie) {
                        System.out.println(p.getEspecie() + ": le faltan " + p.DiasParaVacuna() + " dias");
                    }
                    break;

                case 3:
                    PacienteMascota.ActualizarNombreRed("Letirinaria");
                    System.out.println("nombre actualizado correctamente");
                    break;

                case 4:
                    System.out.println("BYE");
                    break;

                default:
                    System.out.println("opcion no encontrada");
            }

        } while (opcion != 4);
    }
}