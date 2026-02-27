import java.util.Scanner;

/**
 * Actividad #1 - Aplicación en Java para la conversión entre sistemas
 * numéricos.
 * 
 * Operaciones:
 * 1. Decimal a Binario (con longitud en bits)
 * 2. Binario a Decimal
 * 3. Decimal a Hexadecimal (con ancho en dígitos)
 * 4. Hexadecimal a Decimal
 * 5. Binario a Hexadecimal (con ancho en dígitos hexadecimales)
 * 6. Hexadecimal a Binario
 */
public class ConversorSistemasNumericos {

    // =====================================================================
    // 1. Decimal a Binario (especificando longitud en bits)
    // =====================================================================
    public static String decimalABinario(int decimal, int longitudBits) {
        String binario = Integer.toBinaryString(decimal);
        // Rellenar con ceros a la izquierda hasta alcanzar la longitud deseada
        while (binario.length() < longitudBits) {
            binario = "0" + binario;
        }
        return binario;
    }

    // =====================================================================
    // 2. Binario a Decimal
    // =====================================================================
    public static int binarioADecimal(String binario) {
        return Integer.parseInt(binario, 2);
    }

    // =====================================================================
    // 3. Decimal a Hexadecimal (especificando ancho en dígitos)
    // =====================================================================
    public static String decimalAHexadecimal(int decimal, int anchDigitos) {
        String hex = Integer.toHexString(decimal).toUpperCase();
        // Rellenar con ceros a la izquierda hasta alcanzar el ancho deseado
        while (hex.length() < anchDigitos) {
            hex = "0" + hex;
        }
        return hex;
    }

    // =====================================================================
    // 4. Hexadecimal a Decimal
    // =====================================================================
    public static int hexadecimalADecimal(String hexadecimal) {
        return Integer.parseInt(hexadecimal, 16);
    }

    // =====================================================================
    // 5. Binario a Hexadecimal (especificando ancho en dígitos hexadecimales)
    // =====================================================================
    public static String binarioAHexadecimal(String binario, int anchDigitos) {
        int decimal = Integer.parseInt(binario, 2);
        String hex = Integer.toHexString(decimal).toUpperCase();
        while (hex.length() < anchDigitos) {
            hex = "0" + hex;
        }
        return hex;
    }

    // =====================================================================
    // 6. Hexadecimal a Binario
    // =====================================================================
    public static String hexadecimalABinario(String hexadecimal) {
        StringBuilder binario = new StringBuilder();
        for (int i = 0; i < hexadecimal.length(); i++) {
            int valor = Integer.parseInt(String.valueOf(hexadecimal.charAt(i)), 16);
            String bits = Integer.toBinaryString(valor);
            // Cada dígito hexadecimal se representa con exactamente 4 bits
            while (bits.length() < 4) {
                bits = "0" + bits;
            }
            binario.append(bits);
        }
        return binario.toString();
    }

    // =====================================================================
    // Menú principal
    // =====================================================================
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=====================================================");
            System.out.println("  CONVERSOR DE SISTEMAS NUMÉRICOS");
            System.out.println("=====================================================");
            System.out.println("  1. Decimal  ->  Binario");
            System.out.println("  2. Binario  ->  Decimal");
            System.out.println("  3. Decimal  ->  Hexadecimal");
            System.out.println("  4. Hexadecimal -> Decimal");
            System.out.println("  5. Binario  ->  Hexadecimal");
            System.out.println("  6. Hexadecimal -> Binario");
            System.out.println("  0. Salir");
            System.out.println("=====================================================");
            System.out.print("  Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1: {
                    System.out.print("  Ingrese el número decimal: ");
                    int decimal = scanner.nextInt();
                    System.out.print("  Ingrese la longitud en bits: ");
                    int bits = scanner.nextInt();
                    String resultado = decimalABinario(decimal, bits);
                    System.out.println("  Resultado en binario: " + resultado);
                    System.out.println("  Ancho en dígitos (bits): " + resultado.length());
                    break;
                }
                case 2: {
                    System.out.print("  Ingrese el número binario: ");
                    String binario = scanner.next();
                    int resultado = binarioADecimal(binario);
                    System.out.println("  Resultado en decimal: " + resultado);
                    System.out.println("  Ancho en dígitos: " + String.valueOf(resultado).length());
                    break;
                }
                case 3: {
                    System.out.print("  Ingrese el número decimal: ");
                    int decimal = scanner.nextInt();
                    System.out.print("  Ingrese el ancho en dígitos hexadecimales: ");
                    int ancho = scanner.nextInt();
                    String resultado = decimalAHexadecimal(decimal, ancho);
                    System.out.println("  Resultado en hexadecimal: " + resultado);
                    System.out.println("  Ancho en dígitos: " + resultado.length());
                    break;
                }
                case 4: {
                    System.out.print("  Ingrese el número hexadecimal: ");
                    String hex = scanner.next();
                    int resultado = hexadecimalADecimal(hex);
                    System.out.println("  Resultado en decimal: " + resultado);
                    System.out.println("  Ancho en dígitos: " + String.valueOf(resultado).length());
                    break;
                }
                case 5: {
                    System.out.print("  Ingrese el número binario: ");
                    String binario = scanner.next();
                    System.out.print("  Ingrese el ancho en dígitos hexadecimales: ");
                    int ancho = scanner.nextInt();
                    String resultado = binarioAHexadecimal(binario, ancho);
                    System.out.println("  Resultado en hexadecimal: " + resultado);
                    System.out.println("  Ancho en dígitos: " + resultado.length());
                    break;
                }
                case 6: {
                    System.out.print("  Ingrese el número hexadecimal: ");
                    String hex = scanner.next();
                    String resultado = hexadecimalABinario(hex);
                    System.out.println("  Resultado en binario: " + resultado);
                    System.out.println("  Ancho en dígitos (bits): " + resultado.length());
                    break;
                }
                case 0:
                    System.out.println("  ¡Hasta luego!");
                    break;
                default:
                    System.out.println("  Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
