![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Actividad Sumativa 2 – Organización modular y creación de una librería personalizada

## 👤 Autor del proyecto

* **Nombre completo:** Marcos Alexis Escobar Avila
* **Sección:** 007A
* **Carrera:** Analista Programador Computacional

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la continuación del desarrollo de la aplicación LlanquihueTourApp, realizada en el contexto de la asignatura Desarrollo Orientado a Objetos I.

El objetivo principal es implementar un módulo que permita:

*Leer datos desde archivos externos xlsx
*Cargar información en estructuras dinámicas
*Aplicar operaciones de recorrido, búsqueda y filtrado
*Mostrar resultados por consola

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
├── main/
│   ├── java/
│   │   └── com/llanquihuetour/tours/
│   │       ├── data/
│   │       │   └── GestorDatos.java
│   │       │
│   │       ├── model/
│   │       │   └── Tour.java
│   │       │
│   │       ├── service/
│   │       │   └── TourService.java
│   │       │
│   │       └── ui/
│   │           └── Main.java
│   │
│   └── resources/
│       └── tours.xlsx
```

### Descripción de las clases

#### Tour

Clase que representa un tour turístico. Contiene atributos como nombre, comuna y precio. Incluye métodos getters, setters, constructor y sobrescritura del método `toString()` para visualizar la información de forma legible.

#### GestorDatos

Clase encargada de la lectura de archivos externos (tours.xlsx) utilizando Apache POI.

#### TourService

Clase encargada de operar sobre la colección de datos. Utiliza Streams API y retorna resultados seguros con Optional en búsquedas puntuales.

#### Main

Clase principal encargada de ejecutar el programa. Inicializar la carga de datos, invocar el servicio de negocio, mostrar información por consola, ejecutar búsquedas y filtros.

---

## 🛠️ Tecnologías utilizadas

* Java
* Maven
* IntelliJ IDEA
* Programación Orientada a Objetos (POO)
* Apache POI (lectura de Excel)
* Streams API
* ArrayList
* Optional
* Manejo de excepciones (try-catch)
* Lectura de archivos desde resources

---

## ⚙️ Funcionalidades implementadas

* Lectura de datos desde archivo externo .xlsx
* Carga de objetos en estructuras dinámicas (ArrayList)
* Recorrido completo de colecciones
* Búsqueda de tours por nombre
* Filtrado de tours por comuna
* Filtrado de tours por precio máximo (ej: menores a 4000)
* Manejo de resultados opcionales con Optional
* Visualización de resultados por consola
* Manejo básico de errores con try-catch

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/Marcos17e05/LlanquihueTourApp.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que Maven descargue correctamente las dependencias del proyecto.

4. Comprueba que el archivo `tours.xlsx` se encuentre dentro de la carpeta:

```plaintext
src/main/resources
```

5. Compila el proyecto.

6. Ejecuta la clase `Main.java` ubicada en el paquete `ui`.

7. Observa en consola la carga de tours, el recorrido de la colección y los resultados obtenidos mediante los filtros aplicados.

---

## 📄 Archivo de datos

El sistema utiliza un archivo llamado `tours.xlsx` ubicado en la carpeta `resources`, donde cada línea representa un tour utilizando el siguiente formato:

```plaintext
Nombre;Comuna;Precio
```

Ejemplo:

```plaintext
Isla Huar;Calbuco;1200
Valle del Elqui; Vicuña;3200
Laguna del Inca; Los Andes;15600
Saltos del Laja; Cabrero;3400
Capillas de Mármol; Chile Chico;12000
Isla Puluqui;Calbuco;4300
```

---

**Repositorio GitHub:** https://github.com/Marcos17e05/POO-Sumativa2

**Fecha de entrega:** [20/06/2025]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I
