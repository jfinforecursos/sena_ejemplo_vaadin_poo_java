# Documentación del Proyecto: Gestión de Empleados (RestauraApp)

Este proyecto es una aplicación web sencilla desarrollada con **Vaadin Flow** y **Java**, diseñada para la gestión de personal en un entorno de restaurante.

## Arquitectura de Clases (POJOs / Lógica)

El sistema utiliza principios de Programación Orientada a Objetos (POO), específicamente **Herencia** y **Polimorfismo**.

### 1. Clase Base: `Empleado` (Abstracta)
- **Atributos**: `nombre` y `sueldoBase`.
- **Método Abstracto**: `calcularSueldo()`. Obliga a cada tipo de empleado a definir su propia lógica de pago.

### 2. Subclase: `Chef`
- Añade un atributo específico: `bonoCucharaDeOro`.
- **Cálculo de Sueldo**: Suma el `sueldoBase` + `bono`.

### 3. Subclase: `Mesero`
- Añade un atributo específico: `propinasSemanales`.
- **Cálculo de Sueldo**: Suma el `sueldoBase` + `propinas`.

---

## Interfaz de Usuario (Vaadin)

La vista principal `InicioView` centraliza todas las operaciones en una única pantalla fluida.

### Componentes Clave:
- **Formulario Dinámico**:
    - Campos para Nombre y Salario Base.
    - Un selector (`ComboBox`) para definir si es Chef o Mesero.
    - Un campo **Adicional** que cambia su nombre automáticamente (Bono o Propinas) según el cargo seleccionado.
- **Tabla (Grid)**:
    - Muestra los datos principales: Nombre, Sueldo Base y Tipo de Empleado.
    - Muestra el **Sueldo Total** calculado dinámicamente mediante polimorfismo.

---

## Funcionalidades CRUD Completas

El sistema permite gestionar el ciclo de vida completo de los empleados sin recargar la página:

1.  **Crear**: Registra nuevos empleados con validación básica.
2.  **Leer**: Visualización instantánea en la tabla.
3.  **Actualizar**: Al hacer clic en "Editar", el formulario se precarga con los datos del empleado. El botón de registro cambia a "Guardar Cambios".
4.  **Eliminar**: Botón rápido para remover empleados de la lista y actualizar la tabla de inmediato.

---

## Tecnologías Utilizadas
- **Java 17+**: Lenguaje de programación principal.
- **Vaadin Flow**: Framework para la interfaz de usuario web.
- **Maven**: Gestión de dependencias y construcción del proyecto.

---

*Proyecto desarrollado como ejemplo de implementación de CRUD dinámico y lógica polimórfica en Vaadin.*
