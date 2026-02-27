import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * Actividad #3 - Cliente de conversión de sistemas numéricos.
 * 
 * Protocolo de comunicación (separador: espacio " "):
 * Solicitud del cliente: OPERACION param1 [param2]
 * Respuesta del servidor: RESULTADO
 * 
 * Palabras clave de operación:
 * DEC_BIN, BIN_DEC, DEC_HEX, HEX_DEC, BIN_HEX, HEX_BIN
 */
public class Cliente {

    private static final String HOST = "localhost";
    private static final int PUERTO = 9000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try (
                Socket socket = new Socket(HOST, PUERTO);
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {
            System.out.println("=====================================================");
            System.out.println("  CLIENTE - Conversor de Sistemas Numéricos");
            System.out.println("  Conectado al servidor " + HOST + ":" + PUERTO);
            System.out.println("=====================================================");

            int opcion;
            do {
                System.out.println("\n-----------------------------------------------------");
                System.out.println("  Seleccione una opción:");
                System.out.println("  1. Convertir decimal a binario       (DEC_BIN)");
                System.out.println("  2. Convertir binario a decimal       (BIN_DEC)");
                System.out.println("  3. Convertir decimal a hexadecimal   (DEC_HEX)");
                System.out.println("  4. Convertir hexadecimal a decimal   (HEX_DEC)");
                System.out.println("  5. Convertir binario a hexadecimal   (BIN_HEX)");
                System.out.println("  6. Convertir hexadecimal a binario   (HEX_BIN)");
                System.out.println("  0. Salir");
                System.out.println("-----------------------------------------------------");
                System.out.print("  Opción: ");
                opcion = scanner.nextInt();

                String mensaje = "";

                switch (opcion) {
                    case 1: {
                        System.out.print("  Ingrese el número decimal: ");
                        int numero = scanner.nextInt();
                        System.out.print("  Ingrese la longitud en bits: ");
                        int bits = scanner.nextInt();
                        mensaje = "DEC_BIN " + numero + " " + bits;
                        break;
                    }
                    case 2: {
                        System.out.print("  Ingrese el número binario: ");
                        String binario = scanner.next();
                        mensaje = "BIN_DEC " + binario;
                        break;
                    }
                    case 3: {
                        System.out.print("  Ingrese el número decimal: ");
                        int numero = scanner.nextInt();
                        System.out.print("  Ingrese el ancho en dígitos hexadecimales: ");
                        int ancho = scanner.nextInt();
                        mensaje = "DEC_HEX " + numero + " " + ancho;
                        break;
                    }
                    case 4: {
                        System.out.print("  Ingrese el número hexadecimal: ");
                        String hex = scanner.next();
                        mensaje = "HEX_DEC " + hex;
                        break;
                    }
                    case 5: {
                        System.out.print("  Ingrese el número binario: ");
                        String binario = scanner.next();
                        System.out.print("  Ingrese el ancho en dígitos hexadecimales: ");
                        int ancho = scanner.nextInt();
                        mensaje = "BIN_HEX " + binario + " " + ancho;
                        break;
                    }
                    case 6: {
                        System.out.print("  Ingrese el número hexadecimal: ");
                        String hex = scanner.next();
                        mensaje = "HEX_BIN " + hex;
                        break;
                    }
                    case 0: {
                        salida.println("SALIR");
                        System.out.println("\n  Desconectado del servidor. ¡Hasta luego!");
                        continue;
                    }
                    default:
                        System.out.println("  Opción no válida.");
                        continue;
                }

                // Enviar mensaje al servidor
                System.out.println("\n  [ENVIADO]  " + mensaje);
                salida.println(mensaje);

                // Recibir respuesta del servidor
                String respuesta = entrada.readLine();
                System.out.println("  [RECIBIDO] " + respuesta);
                System.out.println("\n  >>> Resultado: " + respuesta);
                System.out.println("  >>> Ancho en dígitos: " + respuesta.length());

            } while (opcion != 0);

        } catch (ConnectException e) {
            System.err.println("  ERROR: No se pudo conectar al servidor en "
                    + HOST + ":" + PUERTO);
            System.err.println("  Asegúrese de que el servidor esté en ejecución.");
        } catch (IOException e) {
            System.err.println("  ERROR: " + e.getMessage());
        }

        scanner.close();
    }
}
