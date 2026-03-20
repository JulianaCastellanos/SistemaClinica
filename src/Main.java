import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Sistema clinica
        // Juliana Castellanos Vanegas

        List<Paciente> lstPacientes = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);

        int op;

        do{
            System.out.println("\n----------Menú----------");
            System.out.println("\n1. Registrar paciente");
            System.out.println("2. Buscar paciente");
            System.out.println("3. Mostrar pacientes");
            System.out.println("4. Salir");

            op = teclado.nextInt();

            switch (op){
                case 1:
                    int opc;
                    System.out.println("\n1. Registrar paciente particular");
                    System.out.println("2. Registrar paciente EPS");
                    System.out.println("3. Registrar paciente VIP");
                    opc = teclado.nextInt();

                    switch (opc){
                        case 1:
                            System.out.println("Ingrese el nombre del paciente: ");
                            String nombre = teclado.next();
                            System.out.println("Ingrese el documento de indentidad del paciente: ");
                            int documento = teclado.nextInt();
                            System.out.println("Ingrese el costo de la consulta: ");
                            double costoConsulta = teclado.nextDouble();

                            PacienteParticular pp1 = new PacienteParticular(nombre, documento, costoConsulta);
                            lstPacientes.add(pp1);
                            break;
                        case 2:
                            break;
                        case 3:
                            break;
                    }


                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    System.out.println("\nHasta pronto...");
                    break;
            }


        } while (op != 4);

    }
}