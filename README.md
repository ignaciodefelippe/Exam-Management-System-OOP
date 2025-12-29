# Exam Management System (EdR) - OOP & Algorithmic Efficiency 🎓

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![Complexity](https://img.shields.io/badge/Performance-O(log%20n)-red?style=for-the-badge)

## 📋 Descripción del Proyecto

Sistema integral para la gestión, simulación y corrección de exámenes de residencia médica ("EdR").

Este proyecto es el resultado de un ciclo completo de ingeniería de software desarrollado en la **Universidad de Buenos Aires (FCEN-UBA)**, dividido en dos etapas críticas:
1.  **Especificación Formal (TP1):** Modelado matemático del problema utilizando **TADs (Tipos Abstractos de Datos)**, lógica de predicados y axiomas para definir el comportamiento del sistema sin ambigüedades.
2.  **Diseño e Implementación (TP2):** Desarrollo en **Java** bajo estrictas restricciones de complejidad temporal y espacial, utilizando estructuras de datos propias (sin utilizar *Java Collections Framework* excepto ArrayList).

> **Contexto de Negocio:** El sistema simula un aula de examen en tiempo real donde los estudiantes pueden **copiarse de vecinos**, acceder a filtraciones ("Dark Web") y donde el sistema debe detectar fraudes automáticamente mediante patrones estadísticos.

## 🚀 Características Técnicas & Desafíos

### 🕵️ Lógica Anti-Fraude (Anti-Cheat)
El sistema implementa algoritmos complejos para detectar integridad académica:
* **Detección de Copias por Proximidad:** Analiza si un estudiante tiene más del 60% de similitud con sus vecinos inmediatos.
* **Detección Estadística:** Marca como sospechoso cualquier examen que coincida en más de un 25% con el promedio global del curso.

### ⚡ Eficiencia Algorítmica (Big-O Constraints)
El núcleo del desafío fue implementar cada operación respetando cotas de complejidad estrictas.

| Operación | Complejidad Lograda | Descripción Técnica |
| :--- | :--- | :--- |
| `nuevoEdR` | $O(E \cdot R)$ | Inicialización masiva de estudiantes y respuestas. |
| `copiarse` | $O(R + \log E)$ | Búsqueda eficiente del vecino con más respuestas usando Heaps/Árboles. |
| `resolver` | $O(\log E)$ | Impacto de una respuesta individual en tiempo logarítmico. |
| `consultarDarkWeb`| $O(k(R + \log E))$ | Reemplazo masivo de exámenes para los $k$ peores promedios. |
| `entregar` | $O(\log E)$ | Finalización del examen y actualización de estructuras de prioridad. |
| `chequearCopias` | $O(E \cdot R)$ | Barrido final para detección de fraude. |
| `corregir` | $O(E \log E)$ | Generación de ranking final de notas (Sort eficiente). |

*(Donde $E$ es cantidad de estudiantes y $R$ cantidad de respuestas)*

## 🛠️ Arquitectura y Estructuras de Datos
Para cumplir con los requisitos de no usar librerías estándar (`java.util.*` prohibido para lógica core), se implementaron:

* **Heaps (Colas de Prioridad):** Fundamentales para mantener ordenados a los estudiantes por criterios dinámicos (quién tiene más respuestas, quién tiene peor nota) en tiempo $O(\log E)$.
* **Listas Enlazadas Custom:** Para manejo dinámico de secuencias sin overhead.
* **Diseño Orientado a Objetos:** Modularización en clases (`Edr`, `Estudiante`, `Heap`, `NotaFinal`) para garantizar encapsulamiento y cohesión.

## 📂 Estructura del Repositorio

```bash
├── src/main/java/     # Código Fuente (Lógica Core y Estructuras)
├── src/test/java/     # Tests Unitarios (JUnit)
├── docs/              # Documentación del ciclo de vida
│   ├── Enunciado_Problema_y_Reglas.pdf      # Reglas de negocio (TP1)
│   ├── Especificacion_Formal_Matematica.pdf # Diseño TAD (TP1 Solución)
│   └── Enunciado_Implementacion.pdf         # Requisitos Big-O (TP2)
└── pom.xml            # Gestión de dependencias (Maven)
