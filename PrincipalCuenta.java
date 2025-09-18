import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        Cuenta cuentaActual = null;
        int opcion = -1;

        do {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear Cuenta");
            System.out.println("2) Conocer la cantidad de Cuentas Creadas");
            System.out.println("3) Listar Cuentas");
            System.out.println("4) Seleccionar Cuenta actual (por codCuenta)");
            System.out.println("5) Depositar");
            System.out.println("6) Retirar");
            System.out.println("7) Consultar Saldo");
            System.out.println("8) Consultar Estado (toString)");
            System.out.println("0) Salir");
            System.out.print("Seleccione una opción: ");

            String linea = sc.nextLine();
            try { opcion = Integer.parseInt(linea); } catch (NumberFormatException e) { opcion = -1; }

            switch (opcion) {
                case 1: {
                    System.out.println("\nCreación de cuenta");
                    System.out.println("a) Cuenta(nombre, saldo)");
                    System.out.println("b) Cuenta(saldo)");
                    System.out.print("Elija (a/b): ");
                    String t = sc.nextLine().trim().toLowerCase();

                    Cuenta c;
                    if ("a".equals(t)) {
                        System.out.print("Nombre del titular: ");
                        String nom = sc.nextLine();
                        System.out.print("Saldo inicial: ");
                        double s = leerDouble(sc);
                        c = new Cuenta(nom, s);
                    } else {
                        System.out.print("Saldo inicial: ");
                        double s = leerDouble(sc);
                        c = new Cuenta(s);
                        System.out.print("¿Asignar nombre ahora? (s/n): ");
                        if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                            System.out.print("Nombre del titular: ");
                            c.setNombreCuentaHabiente(sc.nextLine());
                        }
                    }
                    cuentas.add(c);
                    cuentaActual = c;
                    System.out.println("Cuenta creada: " + c.toString());
                    break;
                }
                case 2: {
                    System.out.println("Cuentas creadas: " + Cuenta.getCantCuentasCreadas());
                    break;
                }
                case 3: {
                    if (cuentas.isEmpty()) System.out.println("No hay cuentas.");
                    else {
                        System.out.println("\nListado:");
                        for (Cuenta c : cuentas) System.out.println(" - " + c.toString());
                    }
                    break;
                }
                case 4: {
                    if (cuentas.isEmpty()) { System.out.println("No hay cuentas."); break; }
                    System.out.print("Ingrese codCuenta (ej. cta-1): ");
                    String codigo = sc.nextLine().trim();
                    Cuenta encontrada = null;
                    for (Cuenta c : cuentas) {
                        if (c.getCodCuenta().equalsIgnoreCase(codigo)) { encontrada = c; break; }
                    }
                    if (encontrada != null) {
                        cuentaActual = encontrada;
                        System.out.println("Cuenta actual: " + cuentaActual.getCodCuenta());
                    } else System.out.println("No existe una cuenta con ese código.");
                    break;
                }
                case 5: {
                    if (cuentaActual == null) { System.out.println("Seleccione cuenta (opción 4)."); break; }
                    System.out.print("Monto a depositar: ");
                    double m = leerDouble(sc);
                    System.out.println("Saldo posterior: " + String.format("%.2f", cuentaActual.depositar(m)));
                    break;
                }
                case 6: {
                    if (cuentaActual == null) { System.out.println("Seleccione cuenta (opción 4)."); break; }
                    System.out.print("Monto a retirar: ");
                    double m = leerDouble(sc);
                    double antes = cuentaActual.getSaldo();
                    double despues = cuentaActual.retirar(m);
                    if (despues == antes && !cuentaActual.validarRetiro(m)) {
                        System.out.println("Retiro inválido (monto <= 0 o supera el saldo).");
                    } else {
                        System.out.println("Saldo posterior: " + String.format("%.2f", despues));
                    }
                    break;
                }
                case 7: {
                    if (cuentaActual == null) { System.out.println("Seleccione cuenta (opción 4)."); break; }
                    System.out.println("Saldo actual: " + String.format("%.2f", cuentaActual.getSaldo()));
                    break;
                }
                case 8: {
                    if (cuentaActual == null) { System.out.println("Seleccione cuenta (opción 4)."); break; }
                    System.out.println(cuentaActual.toString());
                    break;
                }
                case 0: System.out.println("¡Hasta luego!"); break;
                default: System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static double leerDouble(Scanner sc) {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Ingrese un número válido: "); }
        }
    }
}
