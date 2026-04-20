import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Gestor<Estudiante> estudiantes = new Gestor<>();
        Gestor<Reserva> reservas = new Gestor<>();

        Laboratorio lab1 = new Laboratorio("L1", "Lab Redes", 2);

        int opcion;

        do {
            System.out.println("\n--- LAB SCHEDULER ---");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Reservar laboratorio");
            System.out.println("3. Cancelar reserva");
            System.out.println("4. Ver reservas");
            System.out.println("0. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    Estudiante e = new Estudiante(id, nombre, "Sistemas", 1);

                    if (estudiantes.agregar(e)) {
                        System.out.println("Estudiante registrado");
                    } else {
                        System.out.println("Estudiante duplicado");
                    }
                    break;

                case 2:
                    System.out.print("ID estudiante: ");
                    String idBuscar = sc.nextLine();

                    Estudiante encontrado = null;
                    for (Estudiante est : estudiantes.getLista()) {
                        if (est.getId().equals(idBuscar)) {
                            encontrado = est;
                            break;
                        }
                    }

                    if (encontrado != null) {
                        if (lab1.hayDisponibilidad()) {
                            lab1.ocuparEspacio();
                            Reserva r = new Reserva(encontrado, lab1, "10:00");
                            reservas.agregar(r);
                            System.out.println("Reserva confirmada");
                        } else {
                            lab1.agregarCola(encontrado);
                            System.out.println("Sin cupo. Añadido a cola");
                        }
                    } else {
                        System.out.println("Estudiante no encontrado");
                    }
                    break;

                case 3:
                    System.out.print("ID estudiante: ");
                    String idCancel = sc.nextLine();

                    Reserva eliminar = null;

                    for (Reserva r : reservas.getLista()) {
                        if (r.getEstudiante().getId().equals(idCancel)) {
                            eliminar = r;
                            break;
                        }
                    }

                    if (eliminar != null) {
                        reservas.eliminar(eliminar);
                        lab1.liberarEspacio();

                        System.out.println("Reserva cancelada");

                        if (lab1.getDisponibles() > 0) {
                            Estudiante siguiente = lab1.atenderCola();
                            if (siguiente != null) {
                                lab1.ocuparEspacio();
                                reservas.agregar(new Reserva(siguiente, lab1, "10:00"));
                                System.out.println("Asignado desde cola: " + siguiente);
                            }
                        }
                    } else {
                        System.out.println("Reserva no encontrada");
                    }
                    break;

                case 4:
                    for (Reserva r : reservas.getLista()) {
                        System.out.println(r);
                    }
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }
}