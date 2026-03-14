UNIVERSITY MANAGER
Actividad 3 – Programación Orientada a Objetos (Herencia)

DESCRIPCIÓN DEL PROYECTO

Sistema de gestión universitaria desarrollado en Java para aplicar
los conceptos de Programación Orientada a Objetos, específicamente
la implementación de herencia.

El sistema permite:

Registrar un estudiante

Seleccionar tetramestre

Mostrar materias disponibles

Ingresar evaluaciones

Calcular promedio final

Mostrar información del alumno

El proyecto puede ejecutarse en modo consola o mediante una
interfaz gráfica construida con Swing.

ARQUITECTURA DEL PROYECTO

El sistema está dividido en tres archivos principales:

Model.java
Contiene todas las entidades del sistema y la jerarquía de herencia.

Service.java
Contiene la lógica de negocio y administración de datos.

App.java
Punto de entrada del sistema. Permite ejecutar la aplicación
en modo consola o modo interfaz gráfica.

IMPLEMENTACIÓN DE HERENCIA

Se implementó una clase base llamada:

Person

Esta clase contiene los atributos comunes de cualquier persona
dentro del sistema académico.

Atributos principales:

Nombre

Apellido

Edad

Género

Nacionalidad

Dirección

Teléfono de casa

Teléfono móvil

A partir de esta clase se crean las siguientes clases derivadas:

Student
Representa a un estudiante del sistema.

Teacher
Representa a un docente del sistema.

Estructura de herencia:

Person
|
|---- Student
|
|---- Teacher

Esto permite reutilizar código y mantener una estructura orientada
a objetos correcta.

PRINCIPIOS DE PROGRAMACIÓN ORIENTADA A OBJETOS UTILIZADOS

Herencia
Las clases Student y Teacher heredan de la clase Person.

Encapsulación
Los atributos de la clase Person se acceden mediante métodos getter.

Reutilización de código
Las clases derivadas reutilizan atributos y métodos definidos
en la clase base.

Preparación para Polimorfismo
El diseño del sistema permite manejar objetos Student y Teacher
como objetos Person en futuras implementaciones.

FUNCIONALIDADES DEL SISTEMA

El sistema permite:

Registro de estudiantes

Selección de tetramestre

Consulta de materias disponibles

Registro de evaluaciones académicas

Cálculo automático del promedio

Visualización de datos del alumno en la interfaz gráfica

EJECUCIÓN DEL SISTEMA

Compilar el proyecto

javac App.java

Ejecutar la interfaz gráfica

java App

Ejecutar el sistema en modo consola

java App console

ESTRUCTURA DE CARPETAS

universitymanager

App.java

model
Model.java

service
Service.java

AUTOR

Miguel Angel Valles Olivares
Ingeniería en Sistemas

PROPÓSITO

Proyecto académico desarrollado para la materia de
Programación Orientada a Objetos.
