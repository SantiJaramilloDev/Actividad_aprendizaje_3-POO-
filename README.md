# 🏨 Sistema de Reservas de Hotel

**Autor:** Brayan Santiago Jaramillo Amézquita  
**Materia:** Programación Orientada a Objetos II  
**Institución:** IUDigital de Antioquia  
**Profesor:** Ramiro A. Giraldo Escobar  

---

## 📋 Descripción del Proyecto
Este proyecto consiste en el desarrollo de un **Sistema de Reservas de Hotel** implementado en **Java** bajo el paradigma de **Programación Orientada a Objetos (POO)**.  
El sistema permite registrar clientes, crear reservas, listar habitaciones y mostrar estadísticas de manera interactiva a través de la consola.

Además, se aplican dos **patrones de diseño** (Singleton y Factory Method), se hace uso de **programación funcional con Streams y Lambdas**, y se implementa una gestión de errores mediante **try-catch** para garantizar la estabilidad del programa.

---

## 🧩 Características principales

### 🔹 Clases y relaciones
- **Cliente:** contiene la información básica de los usuarios.  
- **Habitacion (abstracta):** clase base con atributos comunes a todos los tipos de habitaciones.  
  - **Suite:** subclase con características especiales.  
  - **Estandar:** subclase básica.  
- **Reserva:** asocia un cliente con una habitación y un rango de fechas.  
- **HotelSistema:** clase Singleton que administra las reservas y habitaciones.  
- **HabitacionFactory:** implementa el patrón Factory Method para crear habitaciones dinámicamente.

### 🔹 Relaciones POO
- **Herencia:** `Suite` y `Estandar` heredan de `Habitacion`.  
- **Asociación:** un `Cliente` puede tener varias `Reservas`.  
- **Composición:** una `Reserva` contiene una `Habitacion`.

---

## 🧠 Patrones de Diseño

| Patrón | Implementación | Descripción |
|--------|----------------|--------------|
| **Singleton** | Clase `HotelSistema` | Garantiza una sola instancia que gestiona todas las reservas y habitaciones. |
| **Factory Method** | Clase `HabitacionFactory` | Facilita la creación de objetos `Habitacion` sin especificar la subclase concreta. |

---

## ⚙️ Programación Funcional

El proyecto usa **Streams y Expresiones Lambda** para simplificar el código:
- `filter()` → buscar reservas por cliente.  
- `mapToDouble()` y `average()` → calcular el precio promedio de las habitaciones reservadas.  
- `forEach()` → mostrar las reservas en consola.

Ejemplo:
```java
reservas.stream()
        .filter(r -> r.getCliente().getDocumento().equals(documento))
        .forEach(r -> System.out.println("Reserva: " + r.getHabitacion().getNumero()));
```

---

## 🧾 Validaciones y manejo de errores

- Uso de `try-catch` para evitar fallos en la ejecución.  
- Validación de fechas (la fecha de salida no puede ser anterior a la fecha de entrada).  
- Mensajes personalizados cuando ocurre una excepción.

Ejemplo:
```java
if (salida.isBefore(entrada)) {
    throw new IllegalArgumentException("⚠️ La fecha de salida debe ser posterior a la de entrada");
}
```

---

## 💻 Interacción por Consola

El programa recibe la información directamente desde la consola, haciendo el sistema **dinámico y amigable para el usuario**.

### Ejemplo de ejecución:
```
=== SISTEMA DE RESERVAS DE HOTEL ===
Ingrese nombre del cliente: Juan Pérez
Ingrese documento del cliente: 12345
Ingrese email del cliente: juan@mail.com
Ingrese el número de habitación (101 o 102): 101
Ingrese fecha de entrada (AAAA-MM-DD): 2025-10-05
Ingrese fecha de salida (AAAA-MM-DD): 2025-10-10

✅ Reserva creada exitosamente!

=== Reservas del cliente ===
Reserva: Habitación 101 (Suite) del 2025-10-05 al 2025-10-10

Precio promedio de habitaciones reservadas: 250.0
```

---

## 🧱 Estructura del Proyecto

```
HotelReserva/
 └── src/
      └── main/
           └── java/
              └── hotel/
                 ├── Cliente.java
                 ├── Habitacion.java
                 ├── Suite.java
                 ├── Estandar.java
                 ├── Reserva.java
                 ├── HotelSistema.java
                 ├── HabitacionFactory.java
                 └── Main.java
 └── pom.xml
 └── README.md
```

---

## ▶️ Ejecución

1. Clonar o descargar el repositorio.  
2. Abrir el proyecto con **IntelliJ IDEA** o **Eclipse** (con soporte para Maven).  
3. Compilar y ejecutar la clase principal:  
   ```bash
   Main.java
   ```
4. Ingresar los datos solicitados en la consola.

---

## 🧩 Tecnologías utilizadas

- **Lenguaje:** Java   
- **Gestor de dependencias:** Maven  
- **Paradigma:** Programación Orientada a Objetos (POO)  
- **IDE recomendado:** IntelliJ IDEA / Eclipse  

---

## 🧠 Conceptos aplicados

- Encapsulamiento  
- Herencia y polimorfismo  
- Relaciones entre clases (asociación, composición)  
- Patrones de diseño (Singleton, Factory)  
- Programación funcional (Streams y Lambdas)  
- Manejo de excepciones  
- Interacción dinámica por consola  

---

## 🎓 Autor
Proyecto desarrollado por **Brayan Santiago Jaramillo Amézuqita**  
para la **Unidad 3 — Evidencia de Aprendizaje**  
del curso **Programación Orientada a Objetos II — IUDigital de Antioquia**.
