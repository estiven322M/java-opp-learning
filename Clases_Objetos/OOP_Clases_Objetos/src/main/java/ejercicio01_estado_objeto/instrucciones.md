# Ejercicio 1: Estado de un Objeto (Sistema de Trenes) ![Description Here](https://raw.githubusercontent.com/moacirrf/netbeans-markdown/main/images/nblogo48x48.png)


## 1. Contexto
El **estado de un objeto** se define como el conjunto de valores que poseen sus atributos en un momento determinado de su ciclo de vida. Este estado es dinámico y muta a través de la ejecución de métodos.

Para gestionar este estado de manera profesional, se utilizan métodos de acceso (`get`) y mutación (`set`), los cuales permiten leer y modificar los valores respectivamente, manteniendo el principio de encapsulamiento.

## 2. Objetivos
Al finalizar la implementación de este ejercicio, el desarrollador será capaz de:
* Modelar el estado de una entidad compleja utilizando clases.
* Implementar tipos enumerados (`enum`) para restringir dominios de valores.
* Construir lógica de validación dentro de métodos modificadores de estado.
* Interpretar requerimientos de negocio y transformarlos en métodos funcionales.

## 3. Enunciado
Se requiere desarrollar un sistema de software que modele el funcionamiento de una **Locomotora de Alta Velocidad**.

### Atributos
La clase `Locomotora` debe gestionar la siguiente información:

1.  **Fabricante:** (String) Nombre de la empresa constructora (ej. Siemens, Alstom).
2.  **Año de fabricación:** (int) Año de puesta en marcha.
3.  **Potencia:** (double) Potencia del motor en Caballos de Vapor (CV).
4.  **Fuente de energía:** (Enum) Valores permitidos: `ELECTRICO`, `DIESEL`, `HIDROGENO`, `MAGLEV`, `HIBRIDO`.
5.  **Categoría de servicio:** (Enum) Valores permitidos: `CERCANIAS`, `INTERCITY`, `ALTA_VELOCIDAD`, `CARGA`.
6.  **Número de vagones:** (int) Cantidad de vagones acoplados.
7.  **Capacidad total:** (int) Número máximo de pasajeros.
8.  **Velocidad máxima:** (double) Límite físico de velocidad en km/h.
9.  **Color corporativo:** (Enum) Valores: `BLANCO`, `ROJO`, `AZUL`, `GRIS`, `VERDE`.
10. **Velocidad actual:** (double) Estado dinámico del tren en un momento dado (inicia en 0).

### Requerimientos Funcionales (Métodos)

1.  **Constructor:** Debe permitir la inicialización de todos los atributos fijos al momento de instanciar el objeto (excepto la velocidad actual, que se asume 0 al inicio).
2.  **Getters y Setters:** Generar métodos de acceso y modificación para todos los atributos.
3.  **Acelerar:**
    * Debe recibir como parámetro la cantidad de velocidad a aumentar (en km/h).
    * **Regla de negocio:** La velocidad resultante **no puede superar** la `Velocidad Máxima`. Si el incremento solicitado excede el límite, se debe ajustar la velocidad al máximo posible y notificar al usuario mediante un mensaje en consola.
4.  **Desacelerar (Frenado Progresivo):**
    * Debe recibir como parámetro la cantidad de velocidad a reducir.
    * **Regla de negocio:** La velocidad resultante **no puede ser negativa**. Si la reducción solicitada es mayor a la velocidad actual, el tren debe detenerse completamente (0 km/h) y notificar el ajuste.
5.  **Frenado de emergencia:**
    * Método sin parámetros que establece inmediatamente la `Velocidad Actual` en `0`.
6.  **Cálculo de tiempo de llegada:**
    * Debe recibir una distancia en kilómetros (double).
    * Debe retornar el tiempo estimado en horas (división de distancia sobre velocidad actual).
    * *Nota:* Se debe manejar el caso donde la velocidad sea 0 para evitar errores matemáticos.
7.  **Mostrar estado:** Método que imprima en consola un resumen de los atributos y el estado actual del tren.

###  Prueba (Método Main)
En la clase principal de ejecución, se debe realizar la siguiente simulación secuencial:

1.  Crear una instancia de `Locomotora` (ej. un tren de Alta Velocidad, eléctrico, con velocidad máxima de 300 km/h).
2.  Establecer su velocidad actual en **100 km/h** (usando el método acelerar o setter).
3.  Acelerar **20 km/h**. (Mostrar nueva velocidad).
4.  Desacelerar **50 km/h**. (Mostrar nueva velocidad).
5.  Ejecutar **Frenado de Emergencia**. (Mostrar nueva velocidad).
6.  Durante cada paso, invocar el método de mostrar estado para verificar los cambios.

---
