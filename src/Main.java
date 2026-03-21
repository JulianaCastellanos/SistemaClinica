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
            System.out.println("\n----------- Menú -----------");
            System.out.println("\n1. Registrar paciente");
            System.out.println("2. Buscar paciente");
            System.out.println("3. Mostrar pacientes");
            System.out.println("4. Calcular costo de consulta");
            System.out.println("5. Salir");

            op = teclado.nextInt();

            System.out.println("\n----------------------------");

            switch (op){
                case 1:
                    //Registrar paciente
                    int opc;
                    System.out.println("\n1. Registrar paciente particular");
                    System.out.println("2. Registrar paciente EPS");
                    System.out.println("3. Registrar paciente VIP");
                    opc = teclado.nextInt();

                    System.out.println("\n----------------------------");

                    System.out.println("\nIngrese el nombre del paciente: ");
                    String nombre = teclado.next();
                    System.out.println("Ingrese el documento de indentidad del paciente: ");
                    int documento = teclado.nextInt();
                    System.out.println("Ingrese el costo de la consulta: ");
                    double costoConsulta = teclado.nextDouble();

                    switch (opc){
                        case 1:
                            PacienteParticular pp1 = new PacienteParticular(nombre, documento, costoConsulta);
                            lstPacientes.add(pp1);
                            break;
                        case 2:
                            System.out.println("Ingrese el nombre de la EPS: ");
                            String eps = teclado.next();
                            PacienteEps pe1 = new PacienteEps(nombre, documento, costoConsulta, eps);
                            lstPacientes.add(pe1);
                            break;
                        case 3:
                            System.out.println("Ingrese la cantidad de años de fidelidad: ");
                            int anios = teclado.nextInt();
                            Pacientevip pv1 = new Pacientevip(nombre, documento, costoConsulta, anios);
                            lstPacientes.add(pv1);
                            break;
                    }

                    break;

                case 2:
                    // buscar paciente

                    System.out.println("\nIngrese el documento del empleado: ");
                    int dc = teclado.nextInt();

                    if (lstPacientes.isEmpty()){
                        System.out.println("- No hay pacientes registrados");
                        break;
                    }

                    Paciente p1 = null;

                    for (Paciente p: lstPacientes){
                        if (p.getDocumento() == dc) {
                            p1 = p;
                            System.out.println(p1.mostrarDatos());
                            break;
                        }
                    }

                    if (p1 == null){
                        System.out.println("- No se han encontrado pacientes con este número de documento");
                        break;
                    }

                    break;

                case 3:
                    // mostrar pacientes

                    int opci;

                    do {
                        System.out.println("\n---------- Mostrar ----------");
                        System.out.println("\n1. Todos los pacientes");
                        System.out.println("2. Pacientes por tipo");
                        System.out.println("3. Pacientes con consulta costosa");
                        System.out.println("4. Paciente que más pago");
                        System.out.println("5. Volver al menú principal");

                        opci = teclado.nextInt();

                        System.out.println("\n----------------------------");

                        switch (opci){
                            case 1:

                                for (Paciente p: lstPacientes){
                                    System.out.println(p.mostrarDatos());
                                    System.out.println("Costo final: " + p.calcularCostoFinal());
                                }
                                break;

                            case 2:

                                System.out.println("\n Seleccione el tipo de paciente");
                                System.out.println("\n1. Pacientes Particulares");
                                System.out.println("2. Pacientes por EPS");
                                System.out.println("3. Pacientes VIP");
                                int opcio = teclado.nextInt();

                                System.out.println("\n----------------------------");

                                switch (opcio){

                                    case 1:
                                        for (Paciente p: lstPacientes){
                                            if (p instanceof PacienteParticular){
                                                System.out.println(p.mostrarDatos());
                                            }
                                        }
                                        break;
                                    case 2:
                                        for (Paciente p: lstPacientes){
                                            if (p instanceof PacienteEps){
                                                System.out.println(p.mostrarDatos());
                                                System.out.println("EPS: " + ((PacienteEps) p).getNombreEps());
                                            }
                                        }
                                        break;
                                    case 3:
                                        for (Paciente p: lstPacientes){
                                            if (p instanceof Pacientevip){
                                                System.out.println(p.mostrarDatos());
                                                System.out.println("Años de Fidelidad: " + ((Pacientevip) p).getAniosFidelidad());
                                            }
                                        }
                                        break;
                                    default:
                                        System.out.println("\nError, opción invalida");
                                        break;
                                }

                                break;

                            case 3:

                                for (Paciente p: lstPacientes){

                                    if (p.esConsultaCostosa()) {
                                        System.out.println(p.mostrarDatos());
                                        break;
                                    }
                                }

                                break;

                            case 4:

                                Paciente p3 =  null;
                                double cf;
                                double cfm = 0;

                                for (Paciente p: lstPacientes){
                                    cf = p.calcularCostoFinal();
                                    if (cf > cfm){
                                        cfm = cf;
                                        p3 = p;
                                    }
                                }

                                System.out.println("\nPaciente que más pago: ");
                                if (p3 != null) {
                                    System.out.println(p3.mostrarDatos());
                                }

                                break;

                            case 5:
                                System.out.println(". . .");
                                break;
                        }

                    } while (opci != 5);

                    break;

                case 4:

                    System.out.println("\nIngrese el documento del empleado: ");
                    int doc = teclado.nextInt();

                    if (lstPacientes.isEmpty()){
                        System.out.println("- No hay pacientes registrados");
                        break;
                    }

                    boolean noencontrado = true;

                    for (Paciente p: lstPacientes){
                        if (p.getDocumento() == doc) {
                            System.out.println("Costo final: " + p.calcularCostoFinal());
                            noencontrado = false;
                            break;
                        }
                    }

                    if (noencontrado){
                        System.out.println("- No se han encontrado pacientes con este número de documento");
                        break;
                    }
                    break;

                case 5:
                    System.out.println("\nHasta pronto...");
                    break;
            }


        } while (op != 5);

    }
}