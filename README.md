# Proyecto de Algoritmos de Ordenamiento y Búsqueda

Este proyecto implementa algoritmos de ordenamiento por inserción y métodos de búsqueda (lineal y binaria) usando Java 17 con Spring Boot y Maven.

## Estructura del Proyecto

```
org.example.busquedas/
├── AplicacionBusquedas.java      (Clase principal con método main)
├── OrdenamientoInsercion.java    (Algoritmo de ordenamiento por inserción)
├── BusquedaLineal.java          (Búsqueda secuencial)
└── BusquedaBinaria.java         (Búsqueda binaria)
```

## Funcionalidades

1. ✅ Genera un arreglo de 20 números enteros aleatorios entre 1 y 100
2. ✅ Imprime el arreglo original
3. ✅ Ordena el arreglo usando el algoritmo de Inserción
4. ✅ Solicita al usuario un número a buscar por consola
5. ✅ Implementa búsqueda lineal con contador de comparaciones
6. ✅ Implementa búsqueda binaria con contador de comparaciones
7. ✅ Compara los resultados y eficiencia de ambos métodos

## Requisitos

- Java 17 o superior
- Maven 3.6 o superior (o usar el Maven wrapper incluido)

## Instrucciones de Ejecución

### Opción 1: Con Maven instalado
```bash
mvn clean compile
mvn spring-boot:run
```

### Opción 2: Con Maven Wrapper (Windows)
```cmd
.\mvnw.cmd clean compile
.\mvnw.cmd spring-boot:run
```

### Opción 3: Con Maven Wrapper (Linux/Mac)
```bash
./mvnw clean compile
./mvnw spring-boot:run
```

### Opción 4: Compilación y ejecución manual
```bash
# Compilar
javac -cp "target/classes" src/main/java/org/example/busquedas/*.java -d target/classes

# Ejecutar
java -cp target/classes org.example.busquedas.AplicacionBusquedas
```

## Configuración de JAVA_HOME (Windows)

Si obtienes el error "JAVA_HOME environment variable is not defined correctly":

1. Localiza tu instalación de Java (ejemplo: `C:\Program Files\Java\jdk-17`)
2. Abre "Variables de entorno" en Windows
3. Crea una nueva variable del sistema llamada `JAVA_HOME`
4. Establece su valor a la ruta de tu JDK
5. Reinicia el terminal

## Ejemplo de Ejecución

```
===========================================
  ALGORITMOS DE ORDENAMIENTO Y BÚSQUEDA  
===========================================

ARREGLO ORIGINAL:
[ 45, 23, 78, 12, 89, 34, 67, 91, 25, 56, 43, 18, 72, 39, 84, 61, 37, 95, 28, 53 ]

ARREGLO ORDENADO (Algoritmo de Inserción):
[ 12, 18, 23, 25, 28, 34, 37, 39, 43, 45, 53, 56, 61, 67, 72, 78, 84, 89, 91, 95 ]

===========================================
Ingrese el número que desea buscar (1-100): 45

=== BÚSQUEDA LINEAL ===
Elemento buscado: 45
✓ Elemento ENCONTRADO en la posición: 0
Comparaciones realizadas: 1

=== BÚSQUEDA BINARIA ===
Elemento buscado: 45
✓ Elemento ENCONTRADO en la posición: 9
Comparaciones realizadas: 3

===========================================
           COMPARACIÓN DE RESULTADOS      
===========================================
✓ Ambos métodos dieron el mismo resultado de búsqueda

EFICIENCIA DE LOS ALGORITMOS:
• Búsqueda Lineal:  1 comparaciones
• Búsqueda Binaria: 3 comparaciones
```

## Análisis de Complejidad

- **Búsqueda Lineal**: O(n) - En el peor caso revisa todos los elementos
- **Búsqueda Binaria**: O(log n) - Divide el problema por la mitad en cada iteración
- **Ordenamiento por Inserción**: O(n²) - Compara cada elemento con los anteriores

## Características del Código

- ✅ Proyecto Spring Boot con Maven
- ✅ Java 17
- ✅ Estructura modular con clases separadas
- ✅ Comentarios explicativos
- ✅ Manejo de entrada por consola
- ✅ Generación de números aleatorios
- ✅ Análisis comparativo de algoritmos
- ✅ Formato de salida legible y profesional
