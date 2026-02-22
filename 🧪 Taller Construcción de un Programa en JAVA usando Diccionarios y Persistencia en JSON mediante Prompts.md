# 🧪 Taller: Construcción de un Programa en JAVA usando Diccionarios y Persistencia en JSON mediante Prompts

## 📌 Contexto del taller

En el desarrollo de software moderno, saber **formular correctamente un problema** y **guiar a una IA mediante prompts claros** es tan importante como programar. En este taller, el estudiante no solo programará en JAVA, sino que **aprenderá a diseñar prompts efectivos** para obtener soluciones correctas, mantenibles y bien estructuradas.

------

## 🎯 Objetivo general

Que el estudiante sea capaz de:

- Diseñar **prompts claros y precisos**
- Construir un programa en **JAVA**
- Usar **diccionarios** como estructura principal de datos
- Implementar **persistencia en archivos JSON**
- Aplicar **manejo básico de errores**
- Comprender la relación entre *prompt → solución generada*

------

## 👥 Público objetivo

- Estudiantes de programación (nivel básico – intermedio)
- Cursos introductorios de JAVA
- Talleres de Prompt Engineering aplicado a código

------

## 🛠️ Requisitos técnicos

- JAVA 3.10+
- Editor de texto o IDE (VS Code recomendado)
- Conocimientos previos:
  - Diccionarios en JAVA
  - Funciones
  - Uso básico de archivos

------

## 📦 Problema a resolver

Se debe construir un **programa de consola en JAVA** que permita gestionar información usando **diccionarios**, con las siguientes características:

### 📂 Dominio del problema (ejemplo)

Sistema de gestión de **contactos** / **productos** / **estudiantes**
 *(el docente puede elegir uno)*

Cada registro debe contener al menos:

- Identificador único
- Nombre
- Un atributo adicional (correo, precio, edad, etc.)

La información debe:

- Guardarse en un **diccionario**
- Persistirse en un **archivo JSON**
- Recuperarse al reiniciar el programa

------

## 🧩 Estructura del taller (por retos)

------

## 🧠 Reto 1: Comprensión del problema mediante prompt

### 📌 Instrucción al estudiante

Redacta un prompt que le pida a una IA **explicar el problema** y **proponer una solución general en JAVA**.

### 🧾 Prompt esperado (ejemplo)

```
---

# 🎯 Prompt Maestro Estructurado por Retos (Versión Académica Guiada)

---

Cursor, quiero que me ayudes a desarrollar un proyecto académico en JAVA siguiendo una metodología por retos progresivos.

El objetivo es construir un programa de consola que gestione información utilizando diccionarios (HashMap) y persistencia en JSON.

Quiero que estructures tu respuesta exactamente en 5 RETOS, desarrollando cada uno de forma pedagógica, clara y explicativa.

---

# 🧠 RETO 1: Comprensión del problema y solución general

1. Explica el problema a resolver: sistema de gestión (contactos, productos o estudiantes).
2. Explica por qué se usará un HashMap como diccionario.
3. Explica cómo funcionará la persistencia en JSON.
4. Describe el flujo general del programa antes de escribir código.
5. No generes aún el programa completo, solo la arquitectura conceptual.

# 📌 Requisitos técnicos obligatorios

* Lenguaje: JAVA
* Programa de consola
* Uso de HashMap como diccionario
* Persistencia en JSON
* Manejo de excepciones
* Código claro y bien estructurado
* Buenas prácticas básicas
* Métodos separados por responsabilidad

---

# 📦 Entregable esperado

* Código completo funcional
* Explicación por cada reto
* Ejemplo de JSON generado
* Explicación técnica del uso de HashMap
* Explicación técnica del proceso de serialización y deserialización

---

Asegúrate de que cada reto esté claramente separado con títulos visibles.
Responde como si estuvieras enseñando a estudiantes.
Mantén claridad, orden y enfoque académico.
Genera código listo para compilar y ejecutar.

---
```

### ✅ Resultado esperado

- Explicación del uso de diccionarios
- Explicación de lectura/escritura de JSON
- Flujo general del programa

```









```



------

## 🧠 Reto 2: Prompt para estructura de datos

### 📌 Instrucción

Crea un prompt que solicite a la IA **definir la estructura del diccionario principal**.

### 🧾 Prompt esperado

```
---

# 🧠 RETO 2: Diseño de la estructura de datos

1. Define la estructura del HashMap principal.
2. Explica por qué el ID será la clave.
3. Muestra cómo se representaría un registro (ejemplo real).
4. Proporciona el código base de la estructura de datos en JAVA.
5. Explica las decisiones de diseño.

---
```

### ✅ Resultado esperado

- Diccionario anidado
- Claves bien definidas
- Identificación del `id` como clave principal

```











```



------

## 🧠 Reto 3: Prompt para persistencia en JSON

### 📌 Instrucción

Diseña un prompt que le pida a la IA **crear funciones para guardar y cargar datos desde un archivo JSON**.

### 🧾 Prompt esperado

```
---

# 🧠 RETO 3: Persistencia en JSON

1. Indica qué librería usarás (Gson o Jackson).
2. Explica cómo convertir el HashMap a JSON.
3. Explica cómo leer el JSON y reconstruir el HashMap.
4. Implementa los métodos:

   * cargarDatos()
   * guardarDatos()
5. Agrega manejo de errores con try-catch.
6. Explica qué ocurre si el archivo no existe.

---

```

### ✅ Resultado esperado

- Uso de `json.dump`
- Uso de `json.load`
- Manejo de `FileNotFoundError`

```











```



------

## 🧠 Reto 4: Prompt para menú interactivo

### 📌 Instrucción

Formula un prompt para crear un **menú de consola** que permita interactuar con el sistema.

### 🧾 Prompt esperado

```
---

# 🧠 RETO 4: Menú interactivo

1. Diseña un menú de consola usando un ciclo while.
2. Implementa las opciones:

   * Agregar registro
   * Consultar por ID
   * Mostrar todos
   * Actualizar
   * Eliminar
   * Salir
3. Usa Scanner para capturar datos.
4. Separa cada operación en métodos independientes.
5. Explica el flujo del menú.

---
```

### ✅ Resultado esperado

- Menú con `while`
- Uso de `input`
- Llamado a funciones

```










```

------

## 🧠 Reto 5: Integración final mediante prompt maestro

### 📌 Instrucción

Construye un **prompt maestro** que integre todo el sistema.

### 🧾 Prompt maestro esperado

```
---

# 🎯 Prompt Maestro Estructurado por Retos (Versión Académica Guiada)

---

Cursor, quiero que me ayudes a desarrollar un proyecto académico en JAVA siguiendo una metodología por retos progresivos.

El objetivo es construir un programa de consola que gestione información utilizando diccionarios (HashMap) y persistencia en JSON.

Quiero que estructures tu respuesta exactamente en 5 RETOS, desarrollando cada uno de forma pedagógica, clara y explicativa.

---

# 🧠 RETO 1: Comprensión del problema y solución general

1. Explica el problema a resolver: sistema de gestión (contactos, productos o estudiantes).
2. Explica por qué se usará un HashMap como diccionario.
3. Explica cómo funcionará la persistencia en JSON.
4. Describe el flujo general del programa antes de escribir código.
5. No generes aún el programa completo, solo la arquitectura conceptual.

---

# 🧠 RETO 2: Diseño de la estructura de datos

1. Define la estructura del HashMap principal.
2. Explica por qué el ID será la clave.
3. Muestra cómo se representaría un registro (ejemplo real).
4. Proporciona el código base de la estructura de datos en JAVA.
5. Explica las decisiones de diseño.

---

# 🧠 RETO 3: Persistencia en JSON

1. Indica qué librería usarás (Gson o Jackson).
2. Explica cómo convertir el HashMap a JSON.
3. Explica cómo leer el JSON y reconstruir el HashMap.
4. Implementa los métodos:

   * cargarDatos()
   * guardarDatos()
5. Agrega manejo de errores con try-catch.
6. Explica qué ocurre si el archivo no existe.

---

# 🧠 RETO 4: Menú interactivo

1. Diseña un menú de consola usando un ciclo while.
2. Implementa las opciones:

   * Agregar registro
   * Consultar por ID
   * Mostrar todos
   * Actualizar
   * Eliminar
   * Salir
3. Usa Scanner para capturar datos.
4. Separa cada operación en métodos independientes.
5. Explica el flujo del menú.

---

# 🧠 RETO 5: Integración final

1. Integra todo en un solo programa funcional.
2. Asegúrate de que:

   * Se carguen datos al iniciar.
   * Se guarden automáticamente los cambios.
   * El código esté limpio y comentado.
3. Muestra un ejemplo del archivo JSON generado.
4. Explica cómo ejecutar el programa.
5. Explica cómo probar cada funcionalidad.

---

# 📌 Requisitos técnicos obligatorios

* Lenguaje: JAVA
* Programa de consola
* Uso de HashMap como diccionario
* Persistencia en JSON
* Manejo de excepciones
* Código claro y bien estructurado
* Buenas prácticas básicas
* Métodos separados por responsabilidad

---

# 📦 Entregable esperado

* Código completo funcional
* Explicación por cada reto
* Ejemplo de JSON generado
* Explicación técnica del uso de HashMap
* Explicación técnica del proceso de serialización y deserialización

---

Asegúrate de que cada reto esté claramente separado con títulos visibles.
Responde como si estuvieras enseñando a estudiantes.
Mantén claridad, orden y enfoque académico.
Genera código listo para compilar y ejecutar.

---
```

------

## 📋 Entregables del estudiante

1. Documento con:
   - Prompts diseñados
   - Explicación breve de cada prompt
2. Código fuente en JAVA
3. Archivo JSON generado por el programa