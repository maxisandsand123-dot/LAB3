import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PacienteMascota {

    private String nombreMascota;
    private Especie especie;
    private float pesoIdeal;
    private String nombreDueno;
    private LocalDate fechaProximaVacuna;

    private static String nombreRedVeterinaria = "VetPlus";

    public PacienteMascota(String nombreMascota, Especie especie, float pesoIdeal, String nombreDueno, LocalDate fechaProximaVacuna) {

        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.pesoIdeal = pesoIdeal;
        this.nombreDueno = nombreDueno;
        this.fechaProximaVacuna = fechaProximaVacuna;
    }

    public long DiasParaVacuna() {
        LocalDate ji = LocalDate.now();
        return ChronoUnit.DAYS.between(ji, fechaProximaVacuna);
    }

    public static void ActualizarNombreRed(String nuevoNombre) {
        nombreRedVeterinaria = nuevoNombre;
    }

    public Especie getEspecie() {
        return especie;
    }

    @Override
    public String toString() {
        return "Nombre de la mascota " + nombreMascota +
                "\nEspecie: " + especie +
                "\nPeso ideal: " + pesoIdeal +
                "\nNombre del dueño: " + nombreDueno +
                "\nFecha de la proxima vacuna: " + fechaProximaVacuna +
                "\nRed veterinaria: " + nombreRedVeterinaria + "\n";
    }
}