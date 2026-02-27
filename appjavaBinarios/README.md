# Conversión entre Sistemas Numéricos — Java

**Universidad del Quindío**
**Infraestructura de Comunicaciones**
**Febrero de 2026**

---

## Estructura del Proyecto

```
appjavaBinarios/
├── ConversorSistemasNumericos.java   ← Actividad #1 (modo texto)
├── Servidor.java                     ← Actividad #2 y #3 (servidor)
├── Cliente.java                      ← Actividad #2 y #3 (cliente)
└── README.md                         ← Este archivo
```

---

## Actividad #1 — Aplicación en modo texto

### Descripción

Aplicación de consola en Java que permite la conversión entre sistemas numéricos: **decimal**, **binario** y **hexadecimal**.

### Operaciones implementadas

| # | Operación | Parámetros de entrada | Ejemplo |
|---|---|---|---|
| 1 | Decimal → Binario | Número decimal, longitud en bits | `10`, `16` → `0000000000001010` |
| 2 | Binario → Decimal | Número binario | `110110` → `54` |
| 3 | Decimal → Hexadecimal | Número decimal, ancho en dígitos | `271`, `4` → `010F` |
| 4 | Hexadecimal → Decimal | Número hexadecimal | `3E1` → `993` |
| 5 | Binario → Hexadecimal | Número binario, ancho en dígitos | `101000011011`, `4` → `0A1B` |
| 6 | Hexadecimal → Binario | Número hexadecimal | `5B1A` → `0101101100011010` |

### Funciones principales

- **`decimalABinario(int decimal, int longitudBits)`**: Convierte un entero decimal a su representación binaria, rellenando con ceros a la izquierda hasta alcanzar la longitud en bits especificada.
- **`binarioADecimal(String binario)`**: Convierte una cadena binaria a su valor entero decimal.
- **`decimalAHexadecimal(int decimal, int anchDigitos)`**: Convierte un entero decimal a hexadecimal (mayúsculas), rellenando con ceros a la izquierda.
- **`hexadecimalADecimal(String hexadecimal)`**: Convierte una cadena hexadecimal a su valor entero decimal.
- **`binarioAHexadecimal(String binario, int anchDigitos)`**: Convierte binario → decimal → hexadecimal, rellenando con ceros.
- **`hexadecimalABinario(String hexadecimal)`**: Convierte cada dígito hexadecimal a 4 bits binarios individualmente.

### Cómo compilar y ejecutar

```bash
javac ConversorSistemasNumericos.java
java ConversorSistemasNumericos
```

### Ejemplo de ejecución

```
=====================================================
  CONVERSOR DE SISTEMAS NUMÉRICOS
=====================================================
  1. Decimal  ->  Binario
  2. Binario  ->  Decimal
  3. Decimal  ->  Hexadecimal
  4. Hexadecimal -> Decimal
  5. Binario  ->  Hexadecimal
  6. Hexadecimal -> Binario
  0. Salir
=====================================================
  Seleccione una opción: 1
  Ingrese el número decimal: 123
  Ingrese la longitud en bits: 12
  Resultado en binario: 000001111011
  Ancho en dígitos (bits): 12
```

---

## Actividad #2 — Análisis del protocolo de capa de aplicación

### Descripción

Se definió un protocolo de comunicación **cliente/servidor** para realizar las conversiones de sistemas numéricos de forma remota. El cliente genera un mensaje con la operación y los parámetros, lo envía al servidor, y este responde con el resultado.

### Especificación del protocolo

| Elemento | Descripción |
|---|---|
| **Transporte** | TCP (Sockets Java) |
| **Puerto** | 9000 |
| **Separador** | Espacio `" "` |
| **Formato solicitud** | `OPERACION param1 [param2]` |
| **Formato respuesta** | Resultado como cadena de texto |
| **Fin de conexión** | Comando `SALIR` |

### Palabras clave del protocolo

| Palabra clave | Operación | Parámetros |
|---|---|---|
| `DEC_BIN` | Decimal → Binario | `numero longitudBits` |
| `BIN_DEC` | Binario → Decimal | `numeroBinario` |
| `DEC_HEX` | Decimal → Hexadecimal | `numero anchoDígitos` |
| `HEX_DEC` | Hexadecimal → Decimal | `numeroHexadecimal` |
| `BIN_HEX` | Binario → Hexadecimal | `numeroBinario anchoDígitos` |
| `HEX_BIN` | Hexadecimal → Binario | `numeroHexadecimal` |
| `SALIR`   | Cerrar conexión | *(ninguno)* |

### Ejemplo de intercambio de mensajes

```
Cliente envía  →  DEC_BIN 123 12
Servidor responde  ←  000001111011

Cliente envía  →  HEX_BIN 5B1A
Servidor responde  ←  0101101100011010

Cliente envía  →  SALIR
(conexión cerrada)
```

### Flujo del protocolo

```
Proceso Cliente                                   Proceso Servidor
─────────────────                                 ──────────────────
1. Muestra menú al usuario
2. Usuario selecciona opción
3. Usuario ingresa parámetros
4. Genera mensaje y envía al servidor ──────────► 1. Recibe el mensaje
                                                  2. Interpreta la operación
                                                  3. Separa los parámetros
                                                  4. Realiza la conversión
                                                  5. Genera respuesta
5. Recibe la respuesta ◄─────────────────────────6. Envía respuesta al cliente
6. Muestra resultado al usuario
```

---

## Actividad #3 — Desarrollo de la aplicación Cliente/Servidor

### Descripción

Implementación en Java del protocolo definido en la Actividad #2 usando **Sockets TCP**. Se crearon dos aplicaciones independientes: `Servidor.java` y `Cliente.java`.

### Servidor (`Servidor.java`)

**Responsabilidades:**
1. Escuchar conexiones entrantes en el puerto **9000**.
2. Recibir mensajes del cliente a través de un `BufferedReader`.
3. Separar los parámetros del mensaje usando `split(" ")`.
4. Identificar la operación con un `switch` sobre la palabra clave.
5. Ejecutar la función de conversión correspondiente.
6. Enviar el resultado al cliente con un `PrintWriter`.
7. Soportar múltiples clientes simultáneos mediante hilos (`Thread`).

**Funciones de conversión** (las mismas de la Actividad #1):
- `decimalABinario()`, `binarioADecimal()`, `decimalAHexadecimal()`
- `hexadecimalADecimal()`, `binarioAHexadecimal()`, `hexadecimalABinario()`

### Cliente (`Cliente.java`)

**Responsabilidades:**
1. Conectarse al servidor en `localhost:9000`.
2. Mostrar el menú de opciones al usuario.
3. Recoger los datos de entrada (número a convertir, ancho, bits).
4. Construir el mensaje según el protocolo: `OPERACION param1 [param2]`.
5. Enviar el mensaje al servidor.
6. Recibir y mostrar la respuesta junto con el ancho en dígitos.
7. Enviar `SALIR` cuando el usuario desee terminar.

### Cómo compilar

```bash
javac Servidor.java Cliente.java
```

### Cómo ejecutar

Abrir **dos terminales** separadas:

**Terminal 1 — Iniciar el servidor:**
```bash
java Servidor
```

Salida esperada:
```
=====================================================
  SERVIDOR - Conversor de Sistemas Numéricos
  Puerto: 9000
=====================================================
  Servidor iniciado. Esperando conexiones...
```

**Terminal 2 — Iniciar el cliente:**
```bash
java Cliente
```

Salida esperada:
```
=====================================================
  CLIENTE - Conversor de Sistemas Numéricos
  Conectado al servidor localhost:9000
=====================================================

-----------------------------------------------------
  Seleccione una opción:
  1. Convertir decimal a binario       (DEC_BIN)
  2. Convertir binario a decimal       (BIN_DEC)
  3. Convertir decimal a hexadecimal   (DEC_HEX)
  4. Convertir hexadecimal a decimal   (HEX_DEC)
  5. Convertir binario a hexadecimal   (BIN_HEX)
  6. Convertir hexadecimal a binario   (HEX_BIN)
  0. Salir
-----------------------------------------------------
  Opción: 1
  Ingrese el número decimal: 123
  Ingrese la longitud en bits: 12

  [ENVIADO]  DEC_BIN 123 12
  [RECIBIDO] 000001111011

  >>> Resultado: 000001111011
  >>> Ancho en dígitos: 12
```

---

## Resultados de verificación

Todas las conversiones fueron probadas con los ejemplos del enunciado:

| Operación | Entrada | Esperado | Obtenido | Estado |
|---|---|---|---|---|
| DEC_BIN | `10`, `16` | `0000000000001010` | `0000000000001010` | ✅ |
| DEC_BIN | `123`, `12` | `000001111011` | `000001111011` | ✅ |
| BIN_DEC | `110110` | `54` | `54` | ✅ |
| BIN_DEC | `1110011` | `115` | `115` | ✅ |
| DEC_HEX | `271`, `4` | `010F` | `010F` | ✅ |
| HEX_DEC | `3E1` | `993` | `993` | ✅ |
| HEX_DEC | `7BD` | `1981` | `1981` | ✅ |
| BIN_HEX | `101000011011`, `4` | `0A1B` | `0A1B` | ✅ |
| BIN_HEX | `1010101101001`, `4` | `1569` | `1569` | ✅ |
| HEX_BIN | `5B1A` | `0101101100011010` | `0101101100011010` | ✅ |
| HEX_BIN | `D75F` | `1101011101011111` | `1101011101011111` | ✅ |
