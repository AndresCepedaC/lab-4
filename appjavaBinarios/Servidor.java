import java.io.*;
import java.net.*;

/**
 * Actividad #3 - Servidor de conversión de sistemas numéricos.
 * 
 * Protocolo de comunicación (separador: espacio " "):
 * Solicitud del cliente: OPERACION param1 [param2]
 * Respuesta del servidor: RESULTADO
 * 
 * Operaciones válidas:
 * DEC_BIN numero longitudBits → resultado binario
 * BIN_DEC binario → resultado decimal
 * DEC_HEX numero anchoDígitos → resultado hexadecimal
 * HEX_DEC hexadecimal → resultado decimal
 * BIN_HEX binario anchoDígitos → resultado hexadecimal
 * HEX_BIN hexadecimal → resultado binario
 * SALIR → cierra la conexión
 */
public class Servidor {

    private static final int PUERTO = 9000;

    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("  SERVIDOR - Conversor de Sistemas Numéricos");
        System.out.println("  Puerto: " + PUERTO);
        System.out.println("=====================================================");

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("  Servidor iniciado. Esperando conexiones...\n");

            while (true) {
                Socket clienteSocket = serverSocket.accept();
                System.out.println("  [CONEXIÓN] Cliente conectado desde: "
                        + clienteSocket.getInetAddress().getHostAddress());

                // Atender al cliente en un hilo
                new Thread(() -> atenderCliente(clienteSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("  Error en el servidor: " + e.getMessage());
        }
    }

    private static void atenderCliente(Socket socket) {
        try (
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {
            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                System.out.println("  [RECIBIDO] " + mensaje);

                if (mensaje.equalsIgnoreCase("SALIR")) {
                    System.out.println("  [DESCONEXIÓN] Cliente desconectado.");
                    break;
                }

                String respuesta = procesarMensaje(mensaje);
                System.out.println("  [ENVIADO]  " + respuesta);
                salida.println(respuesta);
            }
        } catch (IOException e) {
            System.err.println("  [ERROR] " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {
            }
        }
    }

    /**
     * Procesa el mensaje del cliente.
     * 1. Separa los parámetros del mensaje (separador: espacio).
     * 2. Identifica la operación.
     * 3. Realiza la conversión.
     * 4. Retorna el resultado como String.
     */
    private static String procesarMensaje(String mensaje) {
        try {
            String[] partes = mensaje.trim().split(" ");
            String operacion = partes[0].toUpperCase();

            switch (operacion) {
                case "DEC_BIN": {
                    int numero = Integer.parseInt(partes[1]);
                    int bits = Integer.parseInt(partes[2]);
                    return decimalABinario(numero, bits);
                }
                case "BIN_DEC": {
                    return String.valueOf(binarioADecimal(partes[1]));
                }
                case "DEC_HEX": {
                    int numero = Integer.parseInt(partes[1]);
                    int digitos = Integer.parseInt(partes[2]);
                    return decimalAHexadecimal(numero, digitos);
                }
                case "HEX_DEC": {
                    return String.valueOf(hexadecimalADecimal(partes[1]));
                }
                case "BIN_HEX": {
                    int digitos = Integer.parseInt(partes[2]);
                    return binarioAHexadecimal(partes[1], digitos);
                }
                case "HEX_BIN": {
                    return hexadecimalABinario(partes[1]);
                }
                default:
                    return "ERROR: Operación no reconocida: " + operacion;
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    // ========================= FUNCIONES DE CONVERSIÓN =========================

    private static String decimalABinario(int decimal, int longitudBits) {
        String binario = Integer.toBinaryString(decimal);
        while (binario.length() < longitudBits) {
            binario = "0" + binario;
        }
        return binario;
    }

    private static int binarioADecimal(String binario) {
        return Integer.parseInt(binario, 2);
    }

    private static String decimalAHexadecimal(int decimal, int anchDigitos) {
        String hex = Integer.toHexString(decimal).toUpperCase();
        while (hex.length() < anchDigitos) {
            hex = "0" + hex;
        }
        return hex;
    }

    private static int hexadecimalADecimal(String hexadecimal) {
        return Integer.parseInt(hexadecimal, 16);
    }

    private static String binarioAHexadecimal(String binario, int anchDigitos) {
        int decimal = Integer.parseInt(binario, 2);
        String hex = Integer.toHexString(decimal).toUpperCase();
        while (hex.length() < anchDigitos) {
            hex = "0" + hex;
        }
        return hex;
    }

    private static String hexadecimalABinario(String hexadecimal) {
        StringBuilder binario = new StringBuilder();
        for (int i = 0; i < hexadecimal.length(); i++) {
            int valor = Integer.parseInt(String.valueOf(hexadecimal.charAt(i)), 16);
            String bits = Integer.toBinaryString(valor);
            while (bits.length() < 4) {
                bits = "0" + bits;
            }
            binario.append(bits);
        }
        return binario.toString();
    }
}
