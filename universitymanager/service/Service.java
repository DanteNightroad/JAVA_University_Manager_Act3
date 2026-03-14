package service;

import model.Model.*;

import java.util.*;

/*
SERVICE.JAVA

Centraliza todos los servicios del sistema académico.
Incluye:

- Gestión de estudiantes
- Gestión académica
- Registro de evaluaciones
- Catálogo de materias
*/

public class Service {

    /* ===============================
       ESTRUCTURAS PRINCIPALES
       =============================== */

    private List<Student> students;
    private List<AcademicRecord> records;
    private List<Semester> semesters;
    private List<Subject> subjectCatalog;

    /*
    Constructor principal.
    Inicializa todas las estructuras del sistema.
    */

    public Service() {

        students = new ArrayList<>();
        records = new ArrayList<>();
        semesters = new ArrayList<>();
        subjectCatalog = new ArrayList<>();

        initializeSubjects();
    }

    /* ===============================
       REGISTRO DE ESTUDIANTES
       =============================== */

    public void registerStudent(Student student) {
        students.add(student);
    }

    public Student findStudentByName(String fullName) {

        for (Student s : students) {
            if (s.getFullName().equalsIgnoreCase(fullName)) {
                return s;
            }
        }

        return null;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    /* ===============================
       REGISTROS ACADÉMICOS
       =============================== */

    public void addAcademicRecord(AcademicRecord record) {
        records.add(record);
    }

    public double calculateStudentAverage(Student student) {

        double total = 0;
        int count = 0;

        for (AcademicRecord record : records) {

            if (record.getStudent().equals(student)) {

                total += record.getFinalGrade();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return total / count;
    }

    public List<AcademicRecord> getAcademicRecords() {
        return Collections.unmodifiableList(records);
    }

    /* ===============================
       GESTIÓN DE SEMESTRES
       =============================== */

    public void addSemester(Semester semester) {

        if (semester.getNumber() < 1 || semester.getNumber() > 9) {
            throw new IllegalArgumentException("Tetramestre inválido.");
        }

        semesters.add(semester);

        List<Subject> subjects = getSubjectsBySemester(semester.getNumber());

        for (Subject s : subjects) {
            semester.addSubject(s);
        }
    }

    public void enrollStudentInSemester(Semester semester, Student student) {
        semester.enrollStudent(student);
    }

    /* ===============================
       EVALUACIONES
       =============================== */

    public void registerEvaluation(Student student,
                                   Subject subject,
                                   Semester semester,
                                   Evaluation evaluation) {

        AcademicRecord record =
                new AcademicRecord(student, subject, semester, evaluation);

        records.add(record);
    }

    /* ===============================
       CATÁLOGO DE MATERIAS
       =============================== */

    private void initializeSubjects() {

        // Tetramestre 1
        subjectCatalog.add(new Subject("Matemáticas Básicas", 1, 8));
        subjectCatalog.add(new Subject("Introducción a la Programación", 1, 8));
        subjectCatalog.add(new Subject("Lógica Matemática", 1, 6));
        subjectCatalog.add(new Subject("Comunicación Oral y Escrita", 1, 6));
        subjectCatalog.add(new Subject("Fundamentos de Ingeniería", 1, 6));
        subjectCatalog.add(new Subject("Álgebra Lineal", 1, 8));

        // Tetramestre 2
        subjectCatalog.add(new Subject("Cálculo Diferencial", 2, 8));
        subjectCatalog.add(new Subject("Programación Orientada a Objetos", 2, 8));
        subjectCatalog.add(new Subject("Arquitectura de Computadoras", 2, 6));
        subjectCatalog.add(new Subject("Probabilidad y Estadística", 2, 6));
        subjectCatalog.add(new Subject("Base de Datos I", 2, 8));
        subjectCatalog.add(new Subject("Ética Profesional", 2, 4));

        // Tetramestre 3
        subjectCatalog.add(new Subject("Cálculo Integral", 3, 8));
        subjectCatalog.add(new Subject("Estructuras de Datos", 3, 8));
        subjectCatalog.add(new Subject("Base de Datos II", 3, 8));
        subjectCatalog.add(new Subject("Sistemas Operativos", 3, 8));
        subjectCatalog.add(new Subject("Física", 3, 6));
        subjectCatalog.add(new Subject("Redes I", 3, 6));

        // Tetramestre 4
        subjectCatalog.add(new Subject("Programación Web", 4, 8));
        subjectCatalog.add(new Subject("Ecuaciones Diferenciales", 4, 8));
        subjectCatalog.add(new Subject("Redes II", 4, 6));
        subjectCatalog.add(new Subject("Ingeniería de Software", 4, 8));
        subjectCatalog.add(new Subject("Investigación de Operaciones", 4, 6));
        subjectCatalog.add(new Subject("Métodos Numéricos", 4, 6));

        // Tetramestre 5
        subjectCatalog.add(new Subject("Inteligencia Artificial", 5, 8));
        subjectCatalog.add(new Subject("Compiladores", 5, 8));
        subjectCatalog.add(new Subject("Administración de Proyectos", 5, 6));
        subjectCatalog.add(new Subject("Seguridad Informática", 5, 6));
        subjectCatalog.add(new Subject("Desarrollo Móvil", 5, 8));
        subjectCatalog.add(new Subject("Electrónica Digital", 5, 6));

        // Tetramestre 6
        subjectCatalog.add(new Subject("Machine Learning", 6, 8));
        subjectCatalog.add(new Subject("Sistemas Distribuidos", 6, 8));
        subjectCatalog.add(new Subject("Auditoría de Sistemas", 6, 6));
        subjectCatalog.add(new Subject("Arquitectura de Software", 6, 8));
        subjectCatalog.add(new Subject("Emprendimiento Tecnológico", 6, 6));
        subjectCatalog.add(new Subject("Computación en la Nube", 6, 8));

        // Tetramestre 7
        subjectCatalog.add(new Subject("Big Data", 7, 8));
        subjectCatalog.add(new Subject("DevOps", 7, 6));
        subjectCatalog.add(new Subject("Robótica", 7, 6));
        subjectCatalog.add(new Subject("Simulación", 7, 6));
        subjectCatalog.add(new Subject("Blockchain", 7, 6));
        subjectCatalog.add(new Subject("Optativa I", 7, 6));

        // Tetramestre 8
        subjectCatalog.add(new Subject("Ciencia de Datos", 8, 8));
        subjectCatalog.add(new Subject("Ciberseguridad Avanzada", 8, 8));
        subjectCatalog.add(new Subject("IoT", 8, 6));
        subjectCatalog.add(new Subject("Optativa II", 8, 6));
        subjectCatalog.add(new Subject("Gestión Empresarial", 8, 6));
        subjectCatalog.add(new Subject("Proyecto Integrador I", 8, 8));

        // Tetramestre 9
        subjectCatalog.add(new Subject("Proyecto Integrador II", 9, 8));
        subjectCatalog.add(new Subject("Residencia Profesional", 9, 12));
        subjectCatalog.add(new Subject("Seminario de Investigación", 9, 6));
        subjectCatalog.add(new Subject("Legislación Informática", 9, 6));
        subjectCatalog.add(new Subject("Optativa III", 9, 6));
        subjectCatalog.add(new Subject("Ética en IA", 9, 6));
    }

    public List<Subject> getSubjectsBySemester(int semesterNumber) {

        if (semesterNumber < 1 || semesterNumber > 9) {
            throw new IllegalArgumentException("El tetramestre debe estar entre 1 y 9.");
        }

        List<Subject> result = new ArrayList<>();

        for (Subject s : subjectCatalog) {
            if (s.getSemester() == semesterNumber) {
                result.add(s);
            }
        }

        return result;
    }

    public List<Subject> getAllSubjects() {
        return Collections.unmodifiableList(subjectCatalog);
    }

}
