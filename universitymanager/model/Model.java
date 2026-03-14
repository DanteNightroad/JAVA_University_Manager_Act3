package model;

import java.util.*;

/*
MODEL.JAVA
Contiene todas las entidades del modelo del sistema académico.

Centralizar el modelo permite aplicar fácilmente:
- Herencia
- Polimorfismo
- Extensiones futuras
*/

public class Model {

    /* =========================
       PERSON (CLASE BASE)
       ========================= */

    public static class Person {

        protected String firstName;
        protected String middleName;
        protected String lastName;
        protected String motherLastName;

        protected int age;
        protected String gender;
        protected String nationality;

        protected String address;
        protected String homePhone;
        protected String mobilePhone;

        public Person(String firstName,
                      String middleName,
                      String lastName,
                      String motherLastName,
                      int age,
                      String gender,
                      String nationality,
                      String address,
                      String homePhone,
                      String mobilePhone) {

            this.firstName = firstName;
            this.middleName = middleName;
            this.lastName = lastName;
            this.motherLastName = motherLastName;
            this.age = age;
            this.gender = gender;
            this.nationality = nationality;
            this.address = address;
            this.homePhone = homePhone;
            this.mobilePhone = mobilePhone;
        }

        public String getFullName() {
            return firstName + " " +
                    (middleName != null ? middleName + " " : "") +
                    lastName + " " +
                    motherLastName;
        }

        /* ===== GETTERS NECESARIOS PARA LA UI ===== */

        public int getAge() {
            return age;
        }

        public String getGender() {
            return gender;
        }

        public String getNationality() {
            return nationality;
        }

        public String getAddress() {
            return address;
        }

        public String getHomePhone() {
            return homePhone;
        }

        public String getMobilePhone() {
            return mobilePhone;
        }
    }

    /* =========================
       STUDENT
       ========================= */

    public static class Student extends Person {

        public Student(String firstName,
                       String middleName,
                       String lastName,
                       String motherLastName,
                       int age,
                       String gender,
                       String nationality,
                       String address,
                       String homePhone,
                       String mobilePhone) {

            super(firstName,
                  middleName,
                  lastName,
                  motherLastName,
                  age,
                  gender,
                  nationality,
                  address,
                  homePhone,
                  mobilePhone);
        }
    }

    /* =========================
       TEACHER
       ========================= */

    public static class Teacher extends Person {

        private List<Subject> assignedSubjects;

        public Teacher(String firstName,
                       String middleName,
                       String lastName,
                       String motherLastName,
                       int age,
                       String gender,
                       String nationality,
                       String address,
                       String homePhone,
                       String mobilePhone) {

            super(firstName,
                  middleName,
                  lastName,
                  motherLastName,
                  age,
                  gender,
                  nationality,
                  address,
                  homePhone,
                  mobilePhone);

            this.assignedSubjects = new ArrayList<>();
        }

        public void assignSubject(Subject subject) {

            if (assignedSubjects.size() < 3) {
                assignedSubjects.add(subject);
            } else {
                System.out.println("No se pueden asignar más de 3 materias.");
            }
        }

        public List<Subject> getAssignedSubjects() {
            return Collections.unmodifiableList(assignedSubjects);
        }
    }

    /* =========================
       SUBJECT
       ========================= */

    public static class Subject {

        private String name;
        private int semester;
        private int credits;

        public Subject(String name, int semester, int credits) {
            this.name = name;
            this.semester = semester;
            this.credits = credits;
        }

        public String getName() {
            return name;
        }

        public int getSemester() {
            return semester;
        }

        public int getCredits() {
            return credits;
        }

        @Override
        public String toString() {
            return name + " (Tetra " + semester + ")";
        }
    }

    /* =========================
       SEMESTER
       ========================= */

    public static class Semester {

        private int number;
        private List<Subject> subjects;
        private List<Student> students;

        public Semester(int number) {
            this.number = number;
            this.subjects = new ArrayList<>();
            this.students = new ArrayList<>();
        }

        public int getNumber() {
            return number;
        }

        public void addSubject(Subject subject) {
            subjects.add(subject);
        }

        public void enrollStudent(Student student) {
            students.add(student);
        }

        public List<Subject> getSubjects() {
            return subjects;
        }

        public List<Student> getStudents() {
            return students;
        }
    }

    /* =========================
       EVALUATION
       ========================= */

    public static class Evaluation {

        private double projects;
        private double homework;
        private double activities;
        private double partialExam1;
        private double partialExam2;
        private double finalExam;

        public Evaluation(double projects,
                          double homework,
                          double activities,
                          double partialExam1,
                          double partialExam2,
                          double finalExam) {

            this.projects = validateGrade(projects);
            this.homework = validateGrade(homework);
            this.activities = validateGrade(activities);
            this.partialExam1 = validateGrade(partialExam1);
            this.partialExam2 = validateGrade(partialExam2);
            this.finalExam = validateGrade(finalExam);
        }

        private double validateGrade(double grade) {

            if (grade < 0 || grade > 100) {
                throw new IllegalArgumentException("Las calificaciones deben estar entre 0 y 100.");
            }

            return grade;
        }

        public double calculateFinalGrade() {

            return (projects * 0.2) +
                   (homework * 0.2) +
                   (activities * 0.1) +
                   (partialExam1 * 0.1) +
                   (partialExam2 * 0.1) +
                   (finalExam * 0.3);
        }
    }

    /* =========================
       ACADEMIC RECORD
       ========================= */

    public static class AcademicRecord {

        private Student student;
        private Subject subject;
        private Semester semester;
        private Evaluation evaluation;

        public AcademicRecord(Student student,
                              Subject subject,
                              Semester semester,
                              Evaluation evaluation) {

            this.student = student;
            this.subject = subject;
            this.semester = semester;
            this.evaluation = evaluation;
        }

        public double getFinalGrade() {
            return evaluation.calculateFinalGrade();
        }

        public Student getStudent() {
            return student;
        }

        public Subject getSubject() {
            return subject;
        }

        public Semester getSemester() {
            return semester;
        }
    }

    /* =========================
       CAREER
       ========================= */

    public static class Career {

        private String name;
        private List<Subject> subjects;

        public Career(String name, List<Subject> subjects) {
            this.name = name;
            this.subjects = subjects;
        }

        public String getName() {
            return name;
        }

        public List<Subject> getSubjects() {
            return subjects;
        }
    }

}
